# Patterns, schemes, and logo

Token names come from `@DESIGN.md` at the repository root. This file is the home of the ribbon, rings, and logo rules.

## Two patterns, two jobs

Ribbons are the full-bleed field for the cover, section dividers, statements, quotes, and the close. The Feature layout uses a ribbon with a panel. Crop the ribbon freely. Never stretch, tile, or rotate it.

The rings band heads every content slide, `band-height` tall and full width. The rings appear nowhere else.

Never put both on one slide.

The artwork is in `docs/design/assets/patterns/`, with one ribbon and one rings band per scheme. Scheme 1 adds a two-column ribbon variant. Use those files. Never recolor a pattern or redraw it by hand. The SVG pattern files are the approved vector copies of the artwork, so they count as the supplied artwork. `@docs/design/assets.md` lists each file.

Do:

- Crop the ribbon so that at least one full curve is visible. Crop the art rather than scale it to fit.
- Keep the rings band exactly `band-height` and full width. Set the art full width and let the height follow.
- Place type over the calmer, darker areas.
- Add a `midnight-navy` scrim at 45 to 55 percent when text must sit over a busy area.
- Use the supplied artwork for the scheme in use.

Avoid:

- Stretching, tiling, mirroring by hand, or rotating the art.
- Ribbons on content slides, or the rings band on the cover.
- Two patterns, or a pattern and a photo, on one slide.
- Gradients, stripes, or accent lines on top of the pattern.
- Shrinking the ribbon into a small decorative box.

## Color schemes

The brand has four schemes. Scheme 1 is the default. Schemes 2 to 4 swap the ribbon and rings artwork only. A deck uses one scheme. Each scheme belongs to a practice area. `@docs/design/layouts.md` has the assignments.

The supplied artwork already contains these colors. Use them only to match a solid color, such as a chart series or a scrim, to the art.

| Scheme | Core tokens | Rings and highlight |
| --- | --- | --- |
| 1, Unicon Core Topics, the default | `midnight-navy`, `unicon-blue`, `scheme1-core-mid`, `deep-purple`, `scheme1-core-violet` | `light-blue`, `lavender` |
| 2, Ed to Workforce & Public Good Enablement | `scheme2-core-1` to `scheme2-core-4` | `scheme2-rings-1`, `scheme2-rings-2` |
| 3, AI Enablement & IAM-Navigate Identity | `scheme3-core-1` to `scheme3-core-5` | `scheme3-rings` |
| 4, Product & App Dev, Tech Modernization | `scheme4-core-1` to `scheme4-core-5` | `scheme4-rings-1`, `scheme4-rings-2` |

## Logo

The logo has four colorways and two lockups. Shield and wordmark always appear together. Horizontal is the default. Stacked is for square or narrow spaces such as avatars and badges. The stacked lockup is not in this design system. Until the stacked lockup is added, use the horizontal logo in narrow spaces.

| Colorway | When |
| --- | --- |
| Full color | The primary logo: gradient shield and `logo-charcoal` wordmark, on white or cream. |
| White | On ribbons, the rings band, and `midnight-navy`, `unicon-blue`, and `deep-purple` fields. The dark-field default. |
| Logo blue | One color, `logo-blue`, for single-color print and wherever the gradient cannot reproduce. |
| Charcoal | One color, `logo-charcoal`, for partner co-branding and grayscale contexts. |

- Placement: top-right inside the rings band, and bottom-right on full-bleed fields. Top-left only when a slide has no rings band and the right side is full. One logo per slide.
- Clear space: at least X on all four sides, where X is the height of the U-shield mark.
- Size: `logo-width-band` in the rings band, and `logo-width-fullbleed` on full-bleed slides.
- Minimum width: each output has its own floor. On a slide it is `logo-width-min`, 1.2 in. On a screen it is 140 px. In print it is 1 in.
- Avoid: recoloring, stretching, outlining, or effects, and placing the logo over a busy area of the ribbon or across ring lines.
