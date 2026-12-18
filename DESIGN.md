---
version: alpha
name: Unicon Presentation System 2026
description: The 2026 Unicon presentation guidelines and brand visual guide, version 2.0, as tokens and rules for decks, reports, and user interfaces.
colors:
  primary: "#123266"
  midnight-navy: "#101d4d"
  unicon-blue: "#123266"
  deep-purple: "#282660"
  royal-blue: "#0b4d8e"
  warm-cream: "#faf6ef"
  white: "#ffffff"
  gold: "#d39c3e"
  bronze-mustard: "#d28940"
  light-blue: "#8aacda"
  lavender: "#aa9bd4"
  stone: "#e8e3dc"
  stone-hairline: "#e3ddd4"
  mist: "#f2eae0"
  caption-gray: "#5a5a5a"
  card-navy-start: "#183672"
  card-navy-end: "#282660"
  card-blue-start: "#063660"
  card-blue-end: "#06487e"
  logo-blue: "#006bb6"
  logo-charcoal: "#404041"
  logo-gradient-start: "#1c81dd"
  logo-gradient-end: "#2196f3"
  scheme1-core-mid: "#18265c"
  scheme1-core-violet: "#413c72"
  scheme2-core-1: "#721438"
  scheme2-core-2: "#87223d"
  scheme2-core-3: "#9a2d3c"
  scheme2-core-4: "#b5473a"
  scheme2-rings-1: "#c58d9a"
  scheme2-rings-2: "#cf9184"
  scheme3-core-1: "#3b1a03"
  scheme3-core-2: "#542507"
  scheme3-core-3: "#863d10"
  scheme3-core-4: "#b5611b"
  scheme3-core-5: "#cc7b27"
  scheme3-rings: "#ffd191"
  scheme4-core-1: "#243849"
  scheme4-core-2: "#364652"
  scheme4-core-3: "#4f4170"
  scheme4-core-4: "#225865"
  scheme4-core-5: "#2b757f"
  scheme4-rings-1: "#87759d"
  scheme4-rings-2: "#aaebe8"
typography:
  cover-hero:
    fontFamily: Montserrat
    fontSize: 80px
    fontWeight: 800
    lineHeight: 0.95
  section-divider:
    fontFamily: Montserrat
    fontSize: 72px
    fontWeight: 800
    lineHeight: 1
  support-line:
    fontFamily: Montserrat
    fontSize: 56px
    fontWeight: 700
    lineHeight: 1.15
  eyebrow:
    fontFamily: Montserrat
    fontSize: 30px
    fontWeight: 600
    lineHeight: 1.2
  slide-title:
    fontFamily: Montserrat
    fontSize: 32px
    fontWeight: 700
    lineHeight: 1.2
  takeaway:
    fontFamily: Montserrat
    fontSize: 28px
    fontWeight: 700
    lineHeight: 1.25
  subhead:
    fontFamily: Montserrat
    fontSize: 22px
    fontWeight: 600
    lineHeight: 1.3
  body:
    fontFamily: Montserrat
    fontSize: 16px
    fontWeight: 400
    lineHeight: 1.45
  caption:
    fontFamily: Montserrat
    fontSize: 12px
    fontWeight: 400
    lineHeight: 1.4
  table-header:
    fontFamily: Montserrat
    fontSize: 12px
    fontWeight: 700
    lineHeight: 1.3
  table-body:
    fontFamily: Montserrat
    fontSize: 12px
    fontWeight: 400
    lineHeight: 1.35
  chart-label:
    fontFamily: Montserrat
    fontSize: 11px
    fontWeight: 500
    lineHeight: 1.2
  chart-axis:
    fontFamily: Montserrat
    fontSize: 10px
    fontWeight: 400
    lineHeight: 1.2
  page-number:
    fontFamily: Montserrat
    fontSize: 10px
    fontWeight: 600
    lineHeight: 1.2
spacing:
  margin-side: 43.2px
  margin-bottom: 32.4px
  band-height: 91.44px
  band-clearance: 32.4px
  gutter: 21.6px
  card-padding-min: 21.6px
  card-padding-max: 28.8px
  content-width: 873.36px
  rhythm-takeaway: 122.4px
  rhythm-support: 165.6px
  rhythm-content: 212.4px
  logo-width-fullbleed: 126px
  logo-width-band: 115.2px
  logo-width-min: 86.4px
  icon-circle-list: 68.4px
  icon-circle-inline: 50.4px
  icon-circle-feature: 93.6px
rounded:
  card: 12.96px
  none: 0px
shadows:
  card: "0 3px 10px rgba(0, 0, 0, 0.22)"
  band: "0 3px 10px rgba(0, 0, 0, 0.22)"
  divider-text: "3.54px 3.54px 0 #d28940"
gradients:
  card-navy: "linear-gradient(135deg, #183672, #282660)"
  card-blue: "linear-gradient(135deg, #063660, #06487e)"
  logo: "linear-gradient(#1c81dd, #2196f3)"
---

# Unicon Presentation System 2026

Built by Kris Hatcher from the Unicon 2026 presentation guidelines, version 2.0. This file calls that document "the guide". The template is the Unicon .pptx deck template that the guide describes.

Follow this file for every visual output: user interfaces, reports, and decks. The tokens above hold the values. The sections below hold the rules. A token name such as `gold` is its key in the front matter, here `colors.gold`.

Scope: one px token equals one point on the 960 by 540 pt slide, so 1 in equals 72 px. Some tokens and sections apply to slides only:

- Spacing tokens: `margin-*`, `content-width`, `rhythm-*`, `band-*`, `logo-width-*`, and `icon-circle-*`.
- Shadows: `shadows.band` and `shadows.divider-text`.
- Patterns: the ribbons and the rings band.
- Type styles: `cover-hero`, `section-divider`, `support-line`, `eyebrow`, `slide-title`, `takeaway`, and `page-number`.

Deck detail is in these files:

- Slide anatomy and the two skeletons: `@docs/design/slides.md`.
- The eighteen layouts and the scheme for each practice area: `@docs/design/layouts.md`.
- Ribbons, the rings band, the four color schemes, and the logo rules: `@docs/design/patterns-logo.md`.
- Charts, tables, and partner slides: `@docs/design/data.md`.
- The logo and pattern files: `@docs/design/assets.md`.

## Overview

Decks that follow this system stay editable in PowerPoint. Version 1.0 decks remain valid. New work follows these values.

Slides are 13.33 by 7.5 in, at 16:9.

Four decisions shape every slide:

1. Each slide carries one message. Write the claim in plain words.
2. Ribbons and rings have separate jobs. Ribbons fill the title, divider, statement, quote, and close slides. The Feature layout uses a ribbon with a panel. The rings band heads every content slide. A slide never has both. `@docs/design/patterns-logo.md` holds the pattern rules.
3. Core colors carry the brand. Use `gold` and `bronze-mustard` to guide attention, never to fill a field. A scheme changes the pattern art only.
4. Keep each slide uncluttered. Build hierarchy from type weight and size. Set margins with `margin-side` and `margin-bottom`. Give surfaces rounded corners and soft shadows.

### Reports and user interfaces

The guide covers slides only. For reports and user interfaces, this design system sets these rules:

- Colors: use the colors and the four pairings under Colors.
- Type: use Montserrat, with weight for hierarchy. Use `subhead` for headings, `body` for running text, and `caption` for captions.
- Tables and charts: follow the table and chart rules in `@docs/design/data.md`.
- Surfaces: use the card surfaces under Components, with `rounded.card` and `shadows.card`.
- Logo: the colorway, clear space, and minimum width rules in `@docs/design/patterns-logo.md` apply. Placement relative to a rings band applies to slides only.
- Sizes: slide sizes are in slide points. Size type and space for the medium of a report or user interface. Keep the hierarchy.

### Decks in Google Slides

Decks are authored and presented in Google Slides. The template is built as .pptx, so produce or edit the deck as .pptx. Then import the .pptx into Google Slides. Choose File, then Import slides, and keep the original theme. Or upload the .pptx to Drive and open it as Slides.

Montserrat must be available in both PowerPoint and Slides, as Typography says. `@docs/design/data.md` says how to build charts for a deck.

## Colors

- `midnight-navy`: the darkest field. It is the ribbon base, the closing page field, and the headline color on cream.
- `unicon-blue`: the rings band, gradient starts, column card headers, and the primary chart series. `primary` holds the same value.
- `deep-purple`: gradient ends, secondary dark fields, and comparison emphasis.
- `royal-blue`: body copy and supporting headings on cream, links, and page numbers.
- `warm-cream`: the default background of a content slide.
- `white`: white card fills, and all type on dark fields, gradient surfaces, and the rings band. It is always available as a background too.
- `gold`: icon circles, numbered markers, eyebrows on dark fields, and the plus badge.
- `bronze-mustard`: the three signature accents under Components, and nothing else.
- `light-blue`: support copy and captions on dark fields.
- `lavender`: one phrase of headline emphasis on dark fields, once per slide.
- `caption-gray`: captions and footnotes on `warm-cream` and white.
- `stone`: column card bodies and quiet neutral surfaces on cream.
- `stone-hairline`: the horizontal table hairlines at 0.5 pt. It is for rules only, never for type.
- `mist`: the fill of the partner-slide chevron, with a soft inner gradient. It is a surface only.

Four pairings cover almost every surface. Each passes WCAG AA for normal text.

- Dark field: a `white` headline, one `lavender` emphasis phrase, and `light-blue` support.
- Light field: a `midnight-navy` headline, `royal-blue` body, and `caption-gray` captions.
- Gradient surface: `white` title and body. Use `gold` for a marker only.
- Neutral surface: a `midnight-navy` title and `royal-blue` body.

Never set `gold` text on `warm-cream`. That pair reaches 2.3:1 contrast. It is the only failing pair the guide names. Never set `royal-blue` text over the pattern. Never put two dark fields side by side without a cream break.

Never set white type on `gold`. White on `gold` is 2.44:1, below the 3:1 that large text needs. White line icons in gold circles stay, because an icon is not text.

The system has two golds. They are not interchangeable. `gold` is the palette accent. `bronze-mustard` matches the mustard on the Unicon homepage. Neither is ever a text color on cream.

The `logo-*` colors belong to the logo artwork only. The `scheme*` colors live inside the pattern art. Use a scheme color only to match a chart series or a scrim to that art.

Charts have their own series rule in `@docs/design/data.md`. The Okabe-Ito colors that rule uses sit only in that file, not in the tokens above.

## Typography

Montserrat is the whole type system. It is a geometric sans typeface with weights for headlines and for body copy. It is free on Google Fonts. Install it before you edit any deck, and pick it from the Google Fonts list in Slides. Hierarchy comes from weight, never from a second typeface.

- ExtraBold and Bold: titles, headlines, decisive statements, and quote pages.
- SemiBold and Medium: eyebrows, subheads, labels, and card titles.
- Regular: body copy, captions, footnotes, and table cells.
- Bold Italic: the tagline, set in `support-line`, and short emphasis lines, on dark fields only. The `support-line` style is italic when it is white, and upright when it is `light-blue`.

Each style has a range in points. Its token holds the value to use.

- `cover-hero`: 72 to 80 pt.
- `section-divider`: 60 to 72 pt.
- `support-line`: 50 to 60 pt.
- `slide-title`: 28 to 32 pt. `slide-title` is 32 pt.
- `takeaway`: 24 to 28 pt.
- `subhead`: 18 to 22 pt.
- `body`: 14 to 16 pt.
- `caption`: 10 to 12 pt.
- `table-body`: 11 to 12 pt.

The floors are absolute: 28 pt for a slide title, 14 pt for body text, and 10 pt for a caption.

## Layout

The `spacing` tokens hold the margins, the rings band, the gutter, card padding, the vertical rhythm, logo widths, and icon circle sizes. This section is the home of the grid.

- Side margins are `margin-side`. Only the rings band and full-bleed art cross them.
- The bottom margin is `margin-bottom`. The page number sits inside it, bottom-right, in the `page-number` style in `royal-blue`.
- Columns: use 2, 3, or 4 equal columns across `content-width`, with `gutter` between them.
- Card padding stays between `card-padding-min` and `card-padding-max`. Titles sit top-left. Never center a block of body copy.
- The rings band is exactly `band-height` tall and full width. Content starts `band-clearance` below it.
- Vertical rhythm: the takeaway headline at `rhythm-takeaway`, the support at `rhythm-support`, and content from `rhythm-content`.

## Elevation & Depth

Depth comes from soft shadows on rounded surfaces. The `shadows` map holds the values as CSS.

- `shadows.card`: outer, 90 degrees, 3 pt offset, 10 pt blur, black at 22 percent. It sits under every card and surface, and under the gold icon circles.
- `shadows.band`: the same shadow, under the rings band. It separates the rings band from the cream body. The rings band has no gold hairline rule.
- `shadows.divider-text`: a text shadow, not a box shadow. It is a hard `bronze-mustard` shadow, 5 pt at 45 degrees, with no blur. Use it on section divider titles and the Q&A close only.

The `gradients` map holds the gradient pairs as CSS. The guide gives an angle only for the two card gradients, so `logo` carries no angle.

- `gradients.card-navy`: `card-navy-start` to `card-navy-end`, top-left to bottom-right at 135 degrees.
- `gradients.card-blue`: `card-blue-start` to `card-blue-end`, top-left to bottom-right at 135 degrees.
- `gradients.logo`: the shield gradient in the full-color logo, from `logo-gradient-start` to `logo-gradient-end`. It is for reference. Apply it only to the logo files.

## Shapes

Every card and surface takes `rounded.card`, which is 0.18 in. It is the only corner radius in the deck. The rings band, full-bleed fields, and table cells take `rounded.none` and stay square. Icon circles, numbered markers, and the plus badge are full circles, with a radius of 50 percent. The rings band and full-bleed fields apply to slides only.

## Voice & Content Strategy

The rules about slides and titles apply to decks only.

- Write one clear message per slide.
- Use sentence case for headlines and titles. Use all caps only for eyebrows and short labels.
- Keep each title to one or two lines.
- Left-align narrative copy. Never center a long paragraph.
- Shorten copy before you shrink it.
- Use bold weight, not color, for emphasis inside body copy.
- Verify every claim, metric, quote, and source.
- Metrics: the rule against an invented metric is under Charts in `@docs/design/data.md`.

## Components

Four surfaces cover every content need. Each takes `rounded.card` and `shadows.card`, with `gutter` between them.

- Gradient card: `gradients.card-navy` with white type. Use it for primary content blocks.
- Blue gradient card: `gradients.card-blue` with white type. Use it for one large feature panel.
- White card: narrative, lists, and diagrams on cream. It has a `midnight-navy` title and `royal-blue` body.
- Column card: a `unicon-blue` header strip over a `stone` body. It has a `midnight-navy` title and a `royal-blue` list.

Icons:

- Style: white line icons in `gold` circles. A deck uses one icon style and one container.
- Drawing: the circle carries the brand, so the icon stays simple. Draw it as a single-weight line, centered, at about 55 percent of the circle diameter.
- Mixing: do not mix filled and outline styles.
- `icon-circle-list`: the gold circle in a list.
- `icon-circle-inline`: the gold circle inline, and the size of a numbered marker.
- `icon-circle-feature`: the gold circle as a feature, and the size of the plus badge.
- Numbers: a number may replace an icon. Set it in bold Montserrat at 14 to 16 pt, in `midnight-navy`, in the same gold circle.
- Plus badge: it marks where four cards meet.
- Slides only: the circle sizes are slide sizes.

The guide names a service-line icon set for six service lines:

- Program & Project Management.
- Application & Product Development.
- Identity & Access Management.
- Interoperability.
- Data & Governance.
- Strategy & Due Diligence.

This design system does not include the set. When you add it, place it inside the circles described here.

Three signature accents use `bronze-mustard`. All are optional. Use them sparingly. They apply to slides only.

- Outline numeral: a year or key figure in Montserrat Regular, with a `bronze-mustard` outline and no fill. It sits behind the tagline, set in `support-line`, on the cover, once per deck.
- North-star mark: a four-point `bronze-mustard` star in the upper left of a statement slide. It signals mission and purpose content.
- Divider shadow: `shadows.divider-text` on section divider titles and the Q&A close, and nowhere else.

Charts and tables: follow `@docs/design/data.md`.

Logos: `@docs/design/assets/logos/logo-horizontal-fullcolor.svg` is the primary logo on white or cream. `@docs/design/assets/logos/logo-horizontal-white.svg` is the default on dark fields. `@docs/design/patterns-logo.md` holds the logo rules.

Patterns: each scheme has a ribbon and a rings band under `docs/design/assets/patterns/`. `@docs/design/patterns-logo.md` holds the pattern rules. Patterns apply to slides only.

## Do's and Don'ts

- Don't use thin weights or faux italics.
- For every other rule, see the sections above and the files under `docs/design/`.
