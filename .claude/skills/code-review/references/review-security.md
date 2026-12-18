# Focused review: security

**Owns:** whether the change lets someone do or see what they should not.

**Leaves to others:** bugs with no attacker (correctness), query cost (data and contracts), dependency upkeep beyond security (architecture).

The checklist follows the OWASP Top Ten 2025 and the OWASP cheat sheet series.

## Evidence comes first

A security finding names a realistic attacker and the path from the entry point to the sink, each anchored to a line. "Unauthenticated internet user", "signed-in user of another tenant", and "contributor who can open a pull request from a fork" are attackers. "Someone" is not. Impact is `recalled` until you have traced the path.

## Checklist

### Authentication

- Every new entry point requires a verified identity: routes, handlers, queue consumers, scheduled jobs, webhooks, and admin tools. Find where the requirement is applied, not where it is assumed.
- A route added outside the group that applies the check.

### Authorization

- Access is denied unless something grants it, and the check runs on the server for every request.
- Each lookup filters by the caller's identity or tenant. An identifier taken from the request selects among records the caller may see. It never widens that set, however hard it is to guess.
- The tenant comes from the verified identity. A tenant value from a header, path, or body is only a selector, and the code confirms the caller belongs to it.
- Raw queries, bulk operations, cache keys, and storage paths carry the tenant too, since a filter at one layer does not cover them.

### Routes that cross tenants on purpose

Support, operations, and reporting routes sometimes read or write across tenants by design. Do not flag these as a leak. Judge them on two things. First, does each use leave an audit record that names the actor and the tenants touched? Second, is the role that may call them as narrow as the job needs?

### Injection

- Queries are parameterized. No request value is joined into query text, including sort columns and table names.
- Shell commands take arguments as a list, with no shell interpreting a joined string.
- Templates receive data, never template source.
- File paths built from input are resolved and checked to lie inside the intended directory.
- Markup is produced through the framework's escaping. Each use of a raw-markup escape hatch has a sanitizer in front of it.
- Input never reaches `eval` or its equivalents.

### Untrusted documents

- XML parsers have document type declarations and external entities turned off.
- Native object deserializers never read untrusted bytes. Input does not choose the type to build.
- Archives are bounded in expanded size and entry paths are checked.

### Secrets

- No credential, token, or key in code, configuration, fixtures, or pipeline files.
- Logs do not contain passwords, tokens, session identifiers, connection strings, keys, or personal data.
- Error responses do not reveal internals.

### Outbound requests

- A destination influenced by input is matched against an allowlist where one is possible. The code builds the URL from a validated host. It does not accept a whole URL.
- Redirects are not followed blindly, and the resolved address is checked, so a trusted name cannot point at an internal or metadata address.

### File handling

- Uploads are limited by type and size. The type is verified from content, not from the client's header.
- The stored name is generated on the server. Stored files are not executable and are served through a handler that checks access.

### Client code

- Session tokens are not kept in web storage, where any script on the page can read them.
- Messages between windows name an exact target origin, and receivers check the sender's origin exactly.

### Pipeline and infrastructure files

- Permissions that grew: broader token scopes, privileged containers, root accounts, wider roles or network rules.
- Checks that were removed or made optional: a deleted scan, a skipped test stage, a relaxed branch rule, an auto-merge rule.
- Secrets echoed to output or baked into an image.
- Third-party steps and dependencies that are unpinned or unverified.
- Untrusted values, such as a branch name or a title, expanded inside a script step.

After the checklist, ask once per Top Ten category whether the diff adds a new instance.
