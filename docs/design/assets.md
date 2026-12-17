# Logo and pattern files

Token names come from `@DESIGN.md` at the repository root.

The files under `docs/design/assets/` are the artwork of the design system. Use them as given. `@docs/design/patterns-logo.md` holds the rules for the logo and the patterns.

## Logos

The files in `docs/design/assets/logos/` are the horizontal Unicon lockups.

| File | Use |
| --- | --- |
| `@docs/design/assets/logos/logo-horizontal-fullcolor.svg` | The primary logo: a gradient shield from `logo-gradient-start` to `logo-gradient-end`, with a `logo-charcoal` wordmark. First choice on white or cream. |
| `@docs/design/assets/logos/logo-horizontal-white.svg` | The dark-field default: ribbons, the rings band, and `midnight-navy`, `unicon-blue`, and `deep-purple` fields. |
| `@docs/design/assets/logos/logo-horizontal-blue.svg` | One color, `logo-blue`, for single-color print and wherever the gradient cannot reproduce. |
| `@docs/design/assets/logos/logo-horizontal-charcoal.svg` | One color, `logo-charcoal`, for partner co-branding and grayscale. |

The full-color and white files are vector copies of the logo in Unicon's published white papers. The blue and charcoal files derive from the full-color file. Each has every fill set to the official logo color of its colorway. For a tool that does not take SVG, render a PNG from the SVG at the size the tool needs.

The one-color blue mark is `logo-blue`, `#006bb6`, the guide's one-color blue. The full-color shield gradient runs from `logo-gradient-start`, `#1c81dd`, to `logo-gradient-end`, `#2196f3`. Both are correct for their own artwork. The gradient stops are tokens for reference only. Never apply them to anything but the logo files.

The marketing template means marketing's production files. The stacked lockup and the EPS and JPEG production files are not in this design system. They live in the marketing template. Until the stacked lockup is added, use the horizontal logo in narrow spaces.

## Patterns

The files in `docs/design/assets/patterns/` are the ribbon and rings artwork, one pair per color scheme. The scheme numbers and names follow the guide, as `@DESIGN.md` names it.

| File | Pattern | Scheme | Template name |
| --- | --- | --- | --- |
| `@docs/design/assets/patterns/scheme1-ribbon-title.svg` | Ribbon | 1, Unicon Core Topics | `background-title.jpeg` |
| `@docs/design/assets/patterns/scheme1-ribbon-twocolumn.svg` | Ribbon, two-column variant | 1, Unicon Core Topics | `background-twoColumn.jpeg` |
| `@docs/design/assets/patterns/scheme1-rings-header.svg` | Rings band | 1, Unicon Core Topics | `background-header.jpeg` |
| `@docs/design/assets/patterns/scheme2-ribbon-title.svg` | Ribbon | 2, Ed to Workforce & Public Good Enablement | `alt1-background-title.jpeg` |
| `@docs/design/assets/patterns/scheme2-rings-header.svg` | Rings band | 2, Ed to Workforce & Public Good Enablement | `alt1-background-header.jpeg` |
| `@docs/design/assets/patterns/scheme3-ribbon-title.svg` | Ribbon | 3, AI Enablement & IAM-Navigate Identity | `alt2-background-title.jpeg` |
| `@docs/design/assets/patterns/scheme3-rings-header.svg` | Rings band | 3, AI Enablement & IAM-Navigate Identity | `alt2-background-header.jpeg` |
| `@docs/design/assets/patterns/scheme4-ribbon-title.svg` | Ribbon | 4, Product & App Dev, Tech Modernization | `alt3-background-title.jpeg` |
| `@docs/design/assets/patterns/scheme4-rings-header.svg` | Rings band | 4, Product & App Dev, Tech Modernization | `alt3-background-header.jpeg` |

The template, as `@DESIGN.md` names it, calls its scheme 1 files `background-*`. It calls the three variations `alt1`, `alt2`, and `alt3`, which are the guide's variations 1, 2, and 3. The Template name column traces each file to its source. Scheme 2 is crimson, scheme 3 is amber, and scheme 4 is teal and violet.

The SVG files are vector copies of the template's JPEG artwork. They scale to any size without compression artifacts.

- Ribbons: the art is very close to 2:1, and the slide is 16:9.
- Rings bands: the art is a strip of about 10.5:1, which matches the 13.33 by 1.27 in rings band almost exactly.
- Two-column ribbon: the same field with the composition shifted for a split layout.
