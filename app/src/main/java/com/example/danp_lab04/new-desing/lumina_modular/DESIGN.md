---
name: Lumina Modular
colors:
  surface: '#faf8ff'
  surface-dim: '#d2d9f4'
  surface-bright: '#faf8ff'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f2f3ff'
  surface-container: '#eaedff'
  surface-container-high: '#e2e7ff'
  surface-container-highest: '#dae2fd'
  on-surface: '#131b2e'
  on-surface-variant: '#494551'
  inverse-surface: '#283044'
  inverse-on-surface: '#eef0ff'
  outline: '#7a7582'
  outline-variant: '#cbc4d2'
  surface-tint: '#6750a4'
  primary: '#4f378a'
  on-primary: '#ffffff'
  primary-container: '#6750a4'
  on-primary-container: '#e0d2ff'
  inverse-primary: '#cfbcff'
  secondary: '#63597c'
  on-secondary: '#ffffff'
  secondary-container: '#e1d4fd'
  on-secondary-container: '#645a7d'
  tertiary: '#765b00'
  on-tertiary: '#ffffff'
  tertiary-container: '#c9a74d'
  on-tertiary-container: '#503d00'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#e9ddff'
  primary-fixed-dim: '#cfbcff'
  on-primary-fixed: '#22005d'
  on-primary-fixed-variant: '#4f378a'
  secondary-fixed: '#e9ddff'
  secondary-fixed-dim: '#cdc0e9'
  on-secondary-fixed: '#1f1635'
  on-secondary-fixed-variant: '#4b4263'
  tertiary-fixed: '#ffdf93'
  tertiary-fixed-dim: '#e7c365'
  on-tertiary-fixed: '#241a00'
  on-tertiary-fixed-variant: '#594400'
  background: '#faf8ff'
  on-background: '#131b2e'
  surface-variant: '#dae2fd'
typography:
  display:
    fontFamily: Plus Jakarta Sans
    fontSize: 40px
    fontWeight: '700'
    lineHeight: 48px
    letterSpacing: -0.02em
  headline-lg:
    fontFamily: Plus Jakarta Sans
    fontSize: 32px
    fontWeight: '700'
    lineHeight: 40px
    letterSpacing: -0.01em
  headline-lg-mobile:
    fontFamily: Plus Jakarta Sans
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 32px
  headline-md:
    fontFamily: Plus Jakarta Sans
    fontSize: 20px
    fontWeight: '600'
    lineHeight: 28px
  body-lg:
    fontFamily: Plus Jakarta Sans
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 28px
  body-md:
    fontFamily: Plus Jakarta Sans
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-md:
    fontFamily: Plus Jakarta Sans
    fontSize: 14px
    fontWeight: '600'
    lineHeight: 20px
    letterSpacing: 0.02em
  label-sm:
    fontFamily: Plus Jakarta Sans
    fontSize: 12px
    fontWeight: '500'
    lineHeight: 16px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 4px
  xs: 0.5rem
  sm: 1rem
  md: 1.5rem
  lg: 2.5rem
  xl: 4rem
  container-max: 1280px
  gutter: 24px
---

## Brand & Style

This design system is built on the principles of **Modern Minimalism**. It is designed for a sophisticated e-commerce experience where the product is the hero, and the interface serves as a quiet, functional framework. 

The aesthetic is defined by extreme clarity, generous whitespace, and a "modular" structure that feels organized and intentional. By utilizing a neutral foundation with swappable primary accents, the system allows for dynamic brand expression without sacrificing its clean, professional integrity. The emotional response should be one of ease, efficiency, and premium quality.

## Colors

The color strategy relies on a "Theme Switcher" logic. The interface maintains a consistent neutral base (whites and grays) while the primary action color pivots between four distinct identities.

- **Surface System:** Use `#ffffff` for the main background and `#f8fafc` (Slate 50) for secondary surfaces like product card backgrounds or inactive inputs to create subtle depth without borders.
- **Typography Colors:** Primary text uses `#0f172a` (Slate 900), while secondary metadata uses `#64748b` (Slate 500).
- **Theme Switching:** When a user selects a color theme, the `primary_color` token updates across the system, affecting buttons, active category pills, price tags, and progress indicators. This transition should be handled via CSS variables for seamless real-time updates.

## Typography

The design system utilizes **Plus Jakarta Sans** for all levels to achieve a contemporary, clean look with a touch of character. 

- **Hierarchy:** Bold weights are reserved for product titles and section headers to ensure immediate scannability.
- **Pricing:** Prices should be rendered in `headline-md` or `body-lg` with a Semi-Bold weight, using the current theme's primary color to draw the eye.
- **Readability:** Body text uses a generous line-height (1.5x) to maintain the feeling of whitespace even within dense product descriptions.

## Layout & Spacing

The system follows a **12-column fluid grid** for desktop and a **single-column fluid layout** for mobile, with a focus on "logical grouping."

- **Modular Rhythm:** A 4px baseline grid ensures consistent vertical rhythm.
- **Margins:** Mobile views should maintain a 16px (1rem) side margin, increasing to 24px (1.5rem) on tablet and desktop.
- **Whitespace:** High-impact sections (like hero banners or product detail titles) should use `lg` or `xl` spacing to create a premium, unhurried feel.
- **Reflow:** On mobile, product cards typically stack or scroll horizontally in a "carousel" format to save vertical space.

## Elevation & Depth

This design system uses a **Soft Tonal** approach to depth. Instead of heavy shadows, we use light-colored surfaces and very diffused, low-opacity shadows.

- **Elevation 1 (Resting):** Used for product cards. A subtle shadow: `0px 4px 20px rgba(0, 0, 0, 0.04)`.
- **Elevation 2 (Interactive/Hover):** When an element is focused or hovered, the shadow deepens slightly: `0px 10px 30px rgba(0, 0, 0, 0.08)`.
- **Z-Index Strategy:** The "Checkout Bar" is a sticky element that sits at the highest z-index, using a backdrop blur (12px) and a semi-transparent white background to maintain context with the content beneath it.

## Shapes

The shape language is consistently **Rounded**, striking a balance between friendly and professional.

- **Standard Radius:** 0.5rem (8px) is the default for buttons, input fields, and small cards.
- **Large Radius:** 1rem (16px) is used for main product cards and container modules to emphasize the "modular" feel.
- **Pills:** Category filters and tags use a fully rounded (pill) shape to distinguish them from actionable buttons.

## Components

### Buttons
- **Primary:** Solid fill using the theme's primary color. White text. No border.
- **Secondary:** Surface-colored background with a 1px border matching the primary color. Primary color text.
- **Ghost:** No background or border. Primary color text. Used for "Cancel" or secondary actions.

### Category Pills
- **Inactive:** Light gray background (`surface_color`) with dark text.
- **Active:** Primary color fill with white text. Horizontal scrolling container for mobile.

### Product Cards
- Cards feature a large image area at the top (aspect ratio 1:1 or 4:5).
- Title in `headline-md`, price in primary color Semi-Bold.
- Subtle `elevation-1` resting state.

### Checkout Bar
- Fixed to the bottom of the viewport on mobile; floating or sidebar-integrated on desktop.
- Contains the total price in bold and a full-width Primary Button.
- Uses a top-border of 1px (`#e2e8f0`) to separate it from the scrolling content.

### Inputs
- Borderless or light-gray border. Focused state uses a 2px primary color outline.
- Labels are always positioned above the field in `label-sm` weight.