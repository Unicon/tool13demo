# Slide anatomy

Two skeletons cover the whole deck. Choose the skeleton by the communication job first. Then choose the layout. The jobs are introduce, explain, show, compare, prove, sequence, and close. Token names come from `@DESIGN.md` at the repository root.

The grid, the margins, and the type ranges live in `@DESIGN.md` under Layout and Typography. The ribbon and rings rules live in `@docs/design/patterns-logo.md`.

## Full-bleed: title, divider, statement, quote, close

The ribbon is the field. Type sits left. The logo sits bottom-right. The Feature layout also uses a ribbon, with a panel, as `@docs/design/layouts.md` says.

| Part | Spec |
| --- | --- |
| Ribbon field | Full-bleed. Use the two-column ribbon file for split layouts. Use the title ribbon file for all other full-bleed slides. |
| Eyebrow | `eyebrow`, `gold`, all caps, 30 pt. Optional. |
| Headline | `section-divider` on a section divider. `cover-hero` on the other full-bleed slides. Both in `white`, bold. One phrase may be `lavender`. |
| Support line | The tagline, set in `support-line`, white bold italic or `light-blue`. |
| Outline numeral | Optional outline year or number behind the support line, `bronze-mustard`. |
| Logo | White, bottom-right, `logo-width-fullbleed`, 0.6 in from the right edge and 0.55 in from the bottom. |

## Content slide

Every content slide has the rings band, a white title, the logo top-right, and a cream body.

| Part | Spec |
| --- | --- |
| Rings band | `band-height` tall, full width, `shadows.band` beneath. The scheme sets the colorway. |
| Slide title | `slide-title`, white, sentence case, vertically centered in the rings band. |
| Logo | White, top-right inside the rings band, `logo-width-band`. |
| Body | `warm-cream`, with the margins and rhythm from `@DESIGN.md`. |
| Takeaway and support | `takeaway` in `midnight-navy`, and the support sentence in `body` in `royal-blue`, both outside the cards. Only captions use `caption-gray`. |
| Surfaces | Gradient or white cards, `rounded.card`, `shadows.card`, `gutter` between them. |

## Working method

Choose the layout that fits the job. Duplicate it. Keep its margins, type hierarchy, and pattern treatment. Replace the copy. Shorten content before you reduce font sizes. Delete every instruction bar and placeholder before you present or share the deck.
