## Pages rendered on the server

These rules apply where a back end renders HTML pages. They apply to every framework, in addition to the rules of that framework. Where the two differ, follow the stricter rule and tell the developer.

User text below means any value that a request, a database row, or another service supplied.

### Output

- Keep the template engine's automatic escaping on. Turn it off for one value only when that value holds no user text, or a sanitizer library cleaned it first.
- Escape for the place the value goes. HTML text, an attribute, and a URL each need their own encoder.
- Do not put user text inside a script block, an event-handler attribute, or a style. Escaping does not make those places safe.
- Send JSON with `Content-Type: application/json`, never as `text/html`.

### Forms and state

- Protect every request that changes state and carries the session cookie with the framework's built-in CSRF protection. If the framework has none, add a CSRF token to each such request.
- Never change state on a GET request.
- Keep CSRF tokens out of URLs and logs.
- Set `SameSite` on the session cookie as a second layer, not as the CSRF defense. Choose `Strict` or `Lax` with the developer, because the value changes how logins and links from other sites behave.
- Send a Content Security Policy on every response, as a second layer behind escaping. Give inline scripts a nonce from the template engine. If the engine cannot supply one, move the scripts into files.

### Accessible forms

- Give every field a label. This includes optional fields and each choice in a group.
- When a submission fails, show the page again. Name each field in error, and describe the problem in text.

### Thymeleaf

- Output text with `th:text` or `[[...]]`, which escape HTML. Use `th:utext` or `[(...)]` only for a value with no user text, or one a sanitizer library cleaned.
- For a value with no user text that a script needs, use `th:inline="javascript"` and `[[...]]`. Thymeleaf then writes a quoted, escaped JavaScript literal. Never use `[(...)]` in a script.
- With Spring Security, set a form's target with `th:action` on the `<form>` element. Spring Security's CSRF support adds its hidden token field to that form.
- Build shared page parts as fragments with `th:fragment`. Bring them in with `th:insert` or `th:replace`.
- We know of no maintained Thymeleaf linter. A review checks each `th:utext` and `[(...)]` by hand.
