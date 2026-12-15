# Voron 2.4r2 — Parametric SolidCraft Recreation

![Voron 2.4r2 Parametric Assembly](docs/preview.webp)

A fully parametric [SolidCraft](https://solidcraft.com) CAD recreation of the **Voron 2.4r2** 3D printer, rebuilt from scratch as native, feature-based `.sc` models directly from the official [Voron Design Voron-2](https://github.com/VoronDesign/Voron-2) STEP and STL reference files.

Rather than importing dumb solids, every printed and sourced part is reconstructed with clean functional datums, named design-intent parameters, DOF-0 sketches, proper feature build order, and real mechanical joints in the top-level assembly.

## Highlights

- **Parametric Top-Level Assembly:** [`voron24.sc`](voron24.sc) links all printed parts, sourced hardware, and the StealthBurner toolhead ([`toolhead_stealthburner.sc`](toolhead_stealthburner.sc)) with physical joints.
- **Native Parametric Parts:**
  - [`parts_printed/`](parts_printed/) — **73** parametric `.sc` files covering **74** printed part configurations (including multi-config `A`/`B` opposite-hand parts and `250`/`300`/`350` mm skirt variants).
  - [`parts_sourced/`](parts_sourced/) — **41** parametric `.sc` BOM components (extrusions, linear rails, steppers, electronics, power supplies, pulleys, bearings, panels, etc.).
- **3D-Print Best Practices:** Preserves Voron's support-free sacrificial counterbore and hex-nut bridging layers, `0.4 mm` first-layer chamfers, heat-set insert bores, and intentionally uses plain tap/clearance bores rather than modelled screw threads on printed parts.
- **Verified Against Stock Voron 2.4r2 Geometry:** Every printed part is audited with 3D boolean volume diffs against the official Voron 2.4r2 reference geometry.

## Switching Build Configurations (`250` / `300` / `350`)

[`voron24.sc`](voron24.sc) includes a **Configuration Table** with pre-configured rows for all three official Voron 2.4r2 build sizes: **`250`**, **`300`**, and **`350`**.

In SolidCraft, open `voron24.sc` and select **`250`**, **`300`**, or **`350`** from the **Configurations** dropdown (or activate a row in the Configuration Table). Switching configurations automatically updates:

- Print volume (`print_volume_x`, `print_volume_y`, `print_volume_z`) and all frame/gantry 2020 extrusion lengths
- MGN9 / MGN12 linear rail lengths and symmetrical mounting hole patterns
- MIC6 aluminium build plate, magnet, and PEI flex plate dimensions
- Linked skirt configurations (`skirt_front.sc`, `skirt_side.sc`, `skirt_rear_center.sc`) and enclosure panel sizes
- X, Y, and Z articulated cable chain link counts and reverse-Bowden PTFE tube length

You can also customize dimensions directly via `print_volume_x`, `print_volume_y`, `print_volume_z`, or add extra frame clearance with `extra_volume_x`, `extra_volume_y`, and `extra_volume_z`.

## Moving the Toolhead & Front Doors

The assembly is rigged so you can pose both the StealthBurner toolhead and the hinged front doors from the **Parameters** panel in SolidCraft (or via `--param` flags in `solidcraft-cli`):

| Parameter | Default | Range / Behavior |
| :--- | :---: | :--- |
| `nozzle_x` | `print_volume_x / 2` | `0 mm` to `print_volume_x` — moves the toolhead along X |
| `nozzle_y` | `print_volume_y / 2` | `0 mm` to `print_volume_y` — moves the X gantry along Y |
| `nozzle_z` | `45 mm` | `0 mm` to `print_volume_z` — nozzle tip height above the PEI build plate (`0 mm` = touching the bed) |
| `door_left_angle` | `120 deg` | `0 deg` (closed) to `180 deg` — swings the left acrylic front door on its hinges |
| `door_right_angle` | `120 deg` | `0 deg` (closed) to `180 deg` — swings the right acrylic front door on its hinges |

When `nozzle_x`, `nozzle_y`, or `nozzle_z` changes, the gantry carriages, articulated X/Y/Z cable chains, and the constant-length reverse-Bowden PTFE tube dynamically recalculate and follow the toolhead.

**Headless CLI example** (render a snapshot with closed doors and the nozzle parked near the front-left corner):

```powershell
solidcraft-cli snapshot --in voron24.sc --out preview.png --view iso `
  --param nozzle_x="50 mm" --param nozzle_y="50 mm" --param nozzle_z="10 mm" `
  --param door_left_angle="0 deg" --param door_right_angle="0 deg"
```

## Printed Parts Accuracy Report

See the full **[3D Volume Diff Report](reports/README.md)** for the complete 74-part breakdown, subsystem summary, and collapsible 4-view (`ISO / FRONT / TOP / LEFT`) diff renders.

| Metric | Result |
| :--- | ---: |
| **Printed Parts Audited** | **74** |
| **Exact Volume Matches (`0.0 / 0.0 mm³`)** | **23 / 74** (31.1%) |
| **Parts `< 1.0%` Volume Diff** | **73 / 74** (98.6%) |
| **Median `% Diff`** | **0.10%** |
| **Overall Fleet Volume Diff** | **0.22%** (`2,517.5 mm³` across `1,125,808.8 mm³`) |

## Repository Layout

```text
.
├── voron24.sc                 # Full parametric Voron 2.4r2 assembly
├── toolhead_stealthburner.sc  # StealthBurner toolhead sub-assembly
├── parts_printed/             # 73 parametric 3D-printed parts (.sc)
├── parts_sourced/             # 41 sourced hardware / BOM parts (.sc)
└── reports/
    ├── README.md              # GitHub-viewable 3D diff report & 4-view gallery
    ├── results.json           # Machine-readable diff metrics for all 74 parts
    └── images/                # 74 WebP 4-view diff renders
```

## Reference & Credits

All original mechanical designs and reference STEP/STL geometry are by **Voron Design**:
- Official repository: [github.com/VoronDesign/Voron-2](https://github.com/VoronDesign/Voron-2)
- StealthBurner toolhead: [github.com/VoronDesign/Voron-Stealthburner](https://github.com/VoronDesign/Voron-Stealthburner)

## License

This project is a modified, parametric SolidCraft derivative of the [Voron Design Voron-2](https://github.com/VoronDesign/Voron-2) and [Voron-Stealthburner](https://github.com/VoronDesign/Voron-Stealthburner) CAD repositories and is licensed under the **GNU General Public License v3.0 (GPL-3.0)** — see [LICENSE](LICENSE) for details.
