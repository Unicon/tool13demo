# Charts, tables, and partner slides

Token names come from `@DESIGN.md` at the repository root.

## Charts

Use brand colors and one message per chart. State what the numbers mean.

- Tools: in a deck, build charts as native PowerPoint charts. They arrive in Google Slides as images, so edit them in PowerPoint. In a report or user interface, render the chart in the report's or app's own tool, with the same colors and rules.
- Series colors:
  - Brand order: the guide, as `@DESIGN.md` names it, orders series as `unicon-blue`, `deep-purple`, `gold`, `light-blue`, and `lavender`.
  - This design system's rule: one to three series use `unicon-blue`, `gold`, and `light-blue`, in that order. Four or five series use the Okabe-Ito colors, in the order `#0072b2`, `#d55e00`, `#009e73`, `#cc79a7`, and `#000000`. For six or more series, split the chart, or label each series directly.
  - Precedence: this rule replaces the brand order in charts.
  - Reason: under protanopia, `unicon-blue` and `deep-purple` are hard to tell apart. Under deuteranopia, `light-blue` and `lavender` are hard to tell apart.
  - `gold` in a chart is a mark, not a field, so the rule that `gold` never fills a field still holds.
- Single comparison: when the story is one comparison, the highlighted series takes `unicon-blue`, and the rest take `stone`. This overrides the series order.
- Title: the chart title is the takeaway, written as a sentence.
- Labels: label values directly. Drop the legend when there is one series. Remove vertical gridlines.
- Type: Montserrat everywhere in the chart, `chart-label` for data labels and `chart-axis` for axes.
- Effects: no 3D, no shadows on bars, and no pie chart with more than four slices.
- Sources: always add a source and a timeframe. Never invent a metric to fill a layout.

## Tables

Tables are for lookup. Keep them plain and easy to scan.

- Header row: `unicon-blue` fill, `table-header` in white.
- Body: `table-body`. The first column is bold `midnight-navy`, and the rest are `royal-blue`.
- Rules: horizontal hairlines only, `stone-hairline` at 0.5 pt. No vertical rules and no outer box.
- Long tables: alternate white and `warm-cream` rows beyond four rows.
- Alignment: left-align text and right-align numbers, with at most one decimal place.
- Size: five columns and five rows by default, with six columns and eight rows at most. Split a larger table across slides.
- Highlight: mark one cell or row with a `gold` left marker, never a fill.

## Logo walls and partner slides

A `mist` chevron with a soft inner gradient carries the statement. It points into the logos, which stack on white to its right.

- Client logos: full color on white. Never recolor them or place them on the pattern.
- Count: four to six logos per slide, stacked and centered. Scale them to equal visual weight, not equal width.
- Statement: it opens with "We are" in `royal-blue` bold, followed by one sentence.
- Grouping: group by relationship type, such as thought leaders, technology enablers, and strategic partners.
