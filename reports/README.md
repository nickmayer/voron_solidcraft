# Voron 2.4r2 Printed Parts — 3D Volume Diff Report

Automated 3D boolean volume comparison between the parametric SolidCraft rebuilds in [`parts_printed/`](../parts_printed/) and the official Voron 2.4r2 stock STEP/STL reference files.

> **Legend:** 🟥 **Red (Missing)** = volume present in stock reference but absent in rebuild (`ref − ours`). 🟩 **Green (Added)** = volume added by rebuild (`ours − ref`). Thin surface tessellation skins (`< 0.1 mm`) and micro-fragments (`< 0.5 mm³`) are filtered as noise. Printed parts intentionally use plain tap/clearance bores rather than modelled screw threads.

## Summary

| Metric | Value |
| :--- | ---: |
| **Total Printed Parts Audited** | **74** |
| **Exact Matches (`0.0 / 0.0 mm³`)** | **23 / 74** (31.1%) |
| **Parts `< 1.0%` Volume Diff** | **73 / 74** (98.6%) |
| **Parts `≥ 1.0%` Volume Diff** | **1 / 74** |
| **Median `% Diff`** | **0.10%** |
| **Mean `% Diff`** | **0.22%** |
| **Total Fleet Volume (Ref)** | **1,125,808.8 mm³** |
| **Total Fleet Diff (Missing + Added)** | **2,517.5 mm³** (1,091.4 missing / 1,426.1 added — **0.22%** overall) |

## Breakdown by Subsystem

| Subsystem | Parts | Exact `0.00%` | `< 1.0%` | Avg `% Diff` | Max `% Diff` | Highest-Diff Part |
| :--- | :---: | :---: | :---: | ---: | ---: | :--- |
| **Gantry** | 18 | 2 | 17/18 | 0.43% | **1.05%** | [`front_idler_right_upper`](#front_idler_right_upper) |
| **Skirts** | 17 | 2 | 17/17 | 0.22% | **0.98%** | [`belt_guard_a`](#belt_guard_a) |
| **Electronics** | 7 | 1 | 7/7 | 0.39% | **0.84%** | [`lrs_200_psu_bracket`](#lrs_200_psu_bracket) |
| **Spool Holder** | 2 | 1 | 2/2 | 0.26% | **0.53%** | [`spool_holder`](#spool_holder) |
| **Z-Assembly** | 11 | 4 | 11/11 | 0.11% | **0.47%** | [`z_tensioner_9mm`](#z_tensioner_9mm) |
| **Exhaust Filter** | 5 | 3 | 5/5 | 0.06% | **0.28%** | [`exhaust_filter_housing`](#exhaust_filter_housing) |
| **Panels** | 13 | 10 | 13/13 | 0.02% | **0.10%** | [`panel_door_handle_a`](#panel_door_handle_a) |
| **Print Bed** | 1 | 0 | 1/1 | 0.02% | **0.02%** | [`z_endstop`](#z_endstop) |

## All 74 Parts (Sorted by `% Diff`)

| # | Part | Subsystem | Status | `% Diff` | Missing (mm³) | Added (mm³) | Ref Vol (mm³) | Diff Bar (`%`) | 4-View |
| ---: | :--- | :--- | :--- | ---: | ---: | ---: | ---: | :---: | :---: |
| 1 | [`front_idler_right_upper`](../parts_printed/front_idler_right_upper.sc) | Gantry | 🔴 ≥ 1% | **1.05%** | 34.3 | 51.8 | 8,197.3 | 🟥🟥🟥🟩🟩🟩🟩🟩⬜⬜ | [Details](#front_idler_right_upper) · [Img](images/front_idler_right_upper.webp) |
| 2 | [`belt_guard_a`](../parts_printed/belt_guard.sc) | Skirts | 🟡 < 1% | **0.98%** | 27.1 | 21.4 | 4,932.8 | 🟥🟥🟥🟥🟥🟩🟩🟩🟩⬜ | [Details](#belt_guard_a) · [Img](images/belt_guard_a.webp) |
| 3 | [`front_idler_left_lower`](../parts_printed/front_idler_left_lower.sc) | Gantry | 🟡 < 1% | **0.87%** | 30.2 | 38.8 | 7,920.8 | 🟥🟥🟥🟩🟩🟩🟩⬜⬜⬜ | [Details](#front_idler_left_lower) · [Img](images/front_idler_left_lower.webp) |
| 4 | [`lrs_200_psu_bracket`](../parts_printed/lrs_200_psu_bracket.sc) | Electronics | 🟡 < 1% | **0.84%** | 1.9 | 60.7 | 7,412.6 | 🟥🟩🟩🟩🟩🟩🟩🟩⬜⬜ | [Details](#lrs_200_psu_bracket) · [Img](images/lrs_200_psu_bracket.webp) |
| 5 | [`cable_cover`](../parts_printed/cable_cover.sc) | Gantry | 🟡 < 1% | **0.79%** | 11.5 | 45.3 | 7,220.4 | 🟥🟩🟩🟩🟩🟩⬜⬜⬜⬜ | [Details](#cable_cover) · [Img](images/cable_cover.webp) |
| 6 | [`endstop_pod_d2f`](../parts_printed/endstop_pod_d2f.sc) | Gantry | 🟡 < 1% | **0.78%** | 61.8 | 9.2 | 9,117.2 | 🟥🟥🟥🟥🟥🟥🟩⬜⬜⬜ | [Details](#endstop_pod_d2f) · [Img](images/endstop_pod_d2f.webp) |
| 7 | [`front_idler_right_lower`](../parts_printed/front_idler_right_lower.sc) | Gantry | 🟡 < 1% | **0.72%** | 24.7 | 93.2 | 16,335.1 | 🟥🟩🟩🟩🟩🟩⬜⬜⬜⬜ | [Details](#front_idler_right_lower) · [Img](images/front_idler_right_lower.webp) |
| 8 | [`mini12864_case_front_insert`](../parts_printed/mini12864_case_front_insert.sc) | Skirts | 🟡 < 1% | **0.68%** | 36.0 | 23.9 | 8,837.4 | 🟥🟥🟥🟩🟩⬜⬜⬜⬜⬜ | [Details](#mini12864_case_front_insert) · [Img](images/mini12864_case_front_insert.webp) |
| 9 | [`front_idler_left_upper`](../parts_printed/front_idler_left_upper.sc) | Gantry | 🟡 < 1% | **0.65%** | 45.9 | 61.7 | 16,641.3 | 🟥🟥🟩🟩🟩⬜⬜⬜⬜⬜ | [Details](#front_idler_left_upper) · [Img](images/front_idler_left_upper.webp) |
| 10 | [`wago_221_415_mount_3x5`](../parts_printed/wago_221_415_mount_3x5.sc) | Electronics | 🟡 < 1% | **0.57%** | 9.3 | 45.3 | 9,595.9 | 🟥🟩🟩🟩🟩⬜⬜⬜⬜⬜ | [Details](#wago_221_415_mount_3x5) · [Img](images/wago_221_415_mount_3x5.webp) |
| 11 | [`pcb_din_clip_v2`](../parts_printed/pcb_din_clip_v2.sc) | Electronics | 🟡 < 1% | **0.55%** | 1.0 | 20.3 | 3,867.7 | 🟥🟩🟩🟩🟩⬜⬜⬜⬜⬜ | [Details](#pcb_din_clip_v2) · [Img](images/pcb_din_clip_v2.webp) |
| 12 | [`spool_holder`](../parts_printed/spool_holder.sc) | Spool Holder | 🟡 < 1% | **0.53%** | 12.9 | 81.0 | 17,812.7 | 🟥🟩🟩🟩🟩⬜⬜⬜⬜⬜ | [Details](#spool_holder) · [Img](images/spool_holder.webp) |
| 13 | [`xy_joint_cable_bridge_2hole`](../parts_printed/xy_joint_cable_bridge_2hole.sc) | Gantry | 🟡 < 1% | **0.52%** | 27.7 | 16.7 | 8,476.3 | 🟥🟥🟥🟩🟩⬜⬜⬜⬜⬜ | [Details](#xy_joint_cable_bridge_2hole) · [Img](images/xy_joint_cable_bridge_2hole.webp) |
| 14 | [`z_tensioner_9mm`](../parts_printed/z_tensioner_9mm.sc) | Z-Assembly | 🟡 < 1% | **0.47%** | 15.8 | 28.0 | 9,368.6 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_tensioner_9mm) · [Img](images/z_tensioner_9mm.webp) |
| 15 | [`tensioner`](../parts_printed/tensioner.sc) | Gantry | 🟡 < 1% | **0.40%** | 26.7 | 5.8 | 8,212.6 | 🟥🟥🟥🟩⬜⬜⬜⬜⬜⬜ | [Details](#tensioner) · [Img](images/tensioner.webp) |
| 16 | [`octopus_bracket`](../parts_printed/octopus_bracket.sc) | Electronics | 🟡 < 1% | **0.36%** | 0.0 | 13.6 | 3,779.3 | 🟩🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#octopus_bracket) · [Img](images/octopus_bracket.webp) |
| 17 | [`xy_joint_left_lower`](../parts_printed/xy_joint_left_lower.sc) | Gantry | 🟡 < 1% | **0.35%** | 57.8 | 99.4 | 44,397.8 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#xy_joint_left_lower) · [Img](images/xy_joint_left_lower.webp) |
| 18 | [`rs25_psu_bracket`](../parts_printed/rs25_psu_bracket.sc) | Electronics | 🟡 < 1% | **0.35%** | 3.0 | 16.8 | 5,637.8 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#rs25_psu_bracket) · [Img](images/rs25_psu_bracket.webp) |
| 19 | [`side_skirt_a_350`](../parts_printed/skirt_side.sc) (`A_350`) | Skirts | 🟡 < 1% | **0.35%** | 98.3 | 25.8 | 35,758.3 | 🟥🟥🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#side_skirt_a_350) · [Img](images/side_skirt_a_350.webp) |
| 20 | [`side_skirt_b_350`](../parts_printed/skirt_side.sc) (`B_350`) | Skirts | 🟡 < 1% | **0.35%** | 98.3 | 25.8 | 35,758.1 | 🟥🟥🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#side_skirt_b_350) · [Img](images/side_skirt_b_350.webp) |
| 21 | [`a_drive_frame_lower`](../parts_printed/a_drive_frame_lower.sc) | Gantry | 🟡 < 1% | **0.35%** | 37.9 | 49.2 | 25,166.9 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#a_drive_frame_lower) · [Img](images/a_drive_frame_lower.webp) |
| 22 | [`a_drive_frame_upper`](../parts_printed/a_drive_frame_upper.sc) | Gantry | 🟡 < 1% | **0.34%** | 53.0 | 29.9 | 24,048.0 | 🟥🟥🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#a_drive_frame_upper) · [Img](images/a_drive_frame_upper.webp) |
| 23 | [`b_drive_frame_lower`](../parts_printed/b_drive_frame_lower.sc) | Gantry | 🟡 < 1% | **0.34%** | 22.9 | 55.4 | 23,234.1 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#b_drive_frame_lower) · [Img](images/b_drive_frame_lower.webp) |
| 24 | [`z_tensioner_bracket`](../parts_printed/z_tensioner_bracket.sc) | Z-Assembly | 🟡 < 1% | **0.32%** | 11.7 | 40.3 | 16,429.0 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_tensioner_bracket) · [Img](images/z_tensioner_bracket.webp) |
| 25 | [`exhaust_filter_housing`](../parts_printed/exhaust_filter_housing.sc) | Exhaust Filter | 🟡 < 1% | **0.28%** | 43.7 | 152.6 | 69,143.0 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#exhaust_filter_housing) · [Img](images/exhaust_filter_housing.webp) |
| 26 | [`b_drive_frame_upper`](../parts_printed/b_drive_frame_upper.sc) | Gantry | 🟡 < 1% | **0.26%** | 9.3 | 52.6 | 24,021.0 | 🟥🟩🟩⬜⬜⬜⬜⬜⬜⬜ | [Details](#b_drive_frame_upper) · [Img](images/b_drive_frame_upper.webp) |
| 27 | [`mini12864_case_rear`](../parts_printed/mini12864_case_rear.sc) | Skirts | 🟢 < 0.25% | **0.24%** | 26.7 | 11.1 | 15,533.7 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#mini12864_case_rear) · [Img](images/mini12864_case_rear.webp) |
| 28 | [`keystone_blank_insert`](../parts_printed/keystone_blank_insert.sc) | Skirts | 🟢 < 0.25% | **0.21%** | 2.9 | 1.8 | 2,253.5 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#keystone_blank_insert) · [Img](images/keystone_blank_insert.webp) |
| 29 | [`power_inlet_filtered`](../parts_printed/power_inlet_filtered.sc) | Skirts | 🟢 < 0.25% | **0.19%** | 36.1 | 40.7 | 41,168.2 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#power_inlet_filtered) · [Img](images/power_inlet_filtered.webp) |
| 30 | [`z_joint_lower`](../parts_printed/z_joint_lower.sc) | Z-Assembly | 🟢 < 0.25% | **0.15%** | 6.4 | 10.3 | 10,775.2 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_joint_lower) · [Img](images/z_joint_lower.webp) |
| 31 | [`front_skirt_a_350`](../parts_printed/skirt_front.sc) (`A_350`) | Skirts | 🟢 < 0.25% | **0.15%** | 19.2 | 42.9 | 42,451.8 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#front_skirt_a_350) · [Img](images/front_skirt_a_350.webp) |
| 32 | [`front_skirt_b_350`](../parts_printed/skirt_front.sc) (`B_350`) | Skirts | 🟢 < 0.25% | **0.15%** | 19.2 | 42.9 | 42,451.4 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#front_skirt_b_350) · [Img](images/front_skirt_b_350.webp) |
| 33 | [`keystone_panel`](../parts_printed/keystone_panel.sc) | Skirts | 🟢 < 0.25% | **0.14%** | 61.9 | 1.8 | 45,650.7 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#keystone_panel) · [Img](images/keystone_panel.webp) |
| 34 | [`z_joint_upper`](../parts_printed/z_joint_upper.sc) | Z-Assembly | 🟢 < 0.25% | **0.11%** | 0.0 | 8.3 | 7,374.6 | 🟩⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_joint_upper) · [Img](images/z_joint_upper.webp) |
| 35 | [`fan_grill_a`](../parts_printed/fan_grill.sc) | Skirts | 🟢 < 0.25% | **0.11%** | 5.7 | 0.0 | 5,310.6 | 🟥⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#fan_grill_a) · [Img](images/fan_grill_a.webp) |
| 36 | [`xy_joint_right_upper`](../parts_printed/xy_joint_right_upper.sc) | Gantry | 🟢 < 0.25% | **0.10%** | 6.5 | 6.6 | 12,711.9 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#xy_joint_right_upper) · [Img](images/xy_joint_right_upper.webp) |
| 37 | [`z_motor_mount`](../parts_printed/z_motor_mount.sc) | Z-Assembly | 🟢 < 0.25% | **0.10%** | 9.2 | 4.9 | 13,905.6 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_motor_mount) · [Img](images/z_motor_mount.webp) |
| 38 | [`panel_door_handle_a`](../parts_printed/panel_door_handle.sc) (`A`) | Panels | 🟢 < 0.25% | **0.10%** | 3.4 | 0.9 | 4,279.9 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#panel_door_handle_a) · [Img](images/panel_door_handle_a.webp) |
| 39 | [`panel_door_handle_b`](../parts_printed/panel_door_handle.sc) (`B`) | Panels | 🟢 < 0.25% | **0.10%** | 3.4 | 0.9 | 4,279.9 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#panel_door_handle_b) · [Img](images/panel_door_handle_b.webp) |
| 40 | [`xy_joint_left_upper`](../parts_printed/xy_joint_left_upper.sc) | Gantry | 🟢 < 0.25% | **0.10%** | 1.5 | 11.6 | 13,224.1 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#xy_joint_left_upper) · [Img](images/xy_joint_left_upper.webp) |
| 41 | [`xy_joint_right_lower`](../parts_printed/xy_joint_right_lower.sc) | Gantry | 🟢 < 0.25% | **0.09%** | 20.7 | 20.3 | 43,946.4 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#xy_joint_right_lower) · [Img](images/xy_joint_right_lower.webp) |
| 42 | [`panel_door_hinge_door`](../parts_printed/panel_door_hinge_door.sc) | Panels | 🟢 < 0.25% | **0.09%** | 0.0 | 2.5 | 2,733.6 | 🟩⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#panel_door_hinge_door) · [Img](images/panel_door_hinge_door.webp) |
| 43 | [`side_fan_support`](../parts_printed/side_fan_support.sc) | Skirts | 🟢 < 0.25% | **0.09%** | 26.5 | 4.0 | 34,395.8 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#side_fan_support) · [Img](images/side_fan_support.webp) |
| 44 | [`mini12864_case_front`](../parts_printed/mini12864_case_front.sc) | Skirts | 🟢 < 0.25% | **0.09%** | 0.0 | 32.2 | 36,903.0 | 🟩⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#mini12864_case_front) · [Img](images/mini12864_case_front.webp) |
| 45 | [`mini12864_case_hinge`](../parts_printed/mini12864_case_hinge.sc) | Skirts | 🟢 < 0.25% | **0.07%** | 4.3 | 1.4 | 8,483.5 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#mini12864_case_hinge) · [Img](images/mini12864_case_hinge.webp) |
| 46 | [`z_drive_baseplate`](../parts_printed/z_drive_baseplate.sc) | Z-Assembly | 🟢 < 0.25% | **0.06%** | 0.0 | 7.1 | 12,275.7 | 🟩⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_drive_baseplate) · [Img](images/z_drive_baseplate.webp) |
| 47 | [`raspberrypi_bracket`](../parts_printed/raspberrypi_bracket.sc) | Electronics | 🟢 < 0.25% | **0.05%** | 0.0 | 2.2 | 4,765.9 | 🟩⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#raspberrypi_bracket) · [Img](images/raspberrypi_bracket.webp) |
| 48 | [`rear_center_skirt_350`](../parts_printed/skirt_rear_center.sc) (`350`) | Skirts | 🟢 < 0.25% | **0.04%** | 34.6 | 2.8 | 87,118.2 | 🟥🟩⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#rear_center_skirt_350) · [Img](images/rear_center_skirt_350.webp) |
| 49 | [`z_endstop`](../parts_printed/z_endstop.sc) | Print Bed | 🟢 < 0.25% | **0.02%** | 0.0 | 1.7 | 7,132.4 | 🟩⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_endstop) · [Img](images/z_endstop.webp) |
| 50 | [`filter_access_cover`](../parts_printed/filter_access_cover.sc) | Exhaust Filter | 🟢 < 0.25% | **0.01%** | 0.0 | 2.7 | 24,492.8 | 🟩⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#filter_access_cover) · [Img](images/filter_access_cover.webp) |
| 51 | [`z_drive_retainer`](../parts_printed/z_drive_retainer.sc) | Z-Assembly | 🟢 < 0.25% | **0.00%** | 0.5 | 0.0 | 19,998.8 | 🟥⬜⬜⬜⬜⬜⬜⬜⬜⬜ | [Details](#z_drive_retainer) · [Img](images/z_drive_retainer.webp) |
| 52 | [`belt_tensioner`](../parts_printed/belt_tensioner.sc) | Z-Assembly | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 1,781.3 | `··········` | [Details](#belt_tensioner) · [Img](images/belt_tensioner.webp) |
| 53 | [`bowden_retainer`](../parts_printed/bowden_retainer.sc) | Spool Holder | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 5,510.5 | `··········` | [Details](#bowden_retainer) · [Img](images/bowden_retainer.webp) |
| 54 | [`btt_knob_light_shield`](../parts_printed/btt_knob_light_shield.sc) | Skirts | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 1,028.9 | `··········` | [Details](#btt_knob_light_shield) · [Img](images/btt_knob_light_shield.webp) |
| 55 | [`exhaust_fan_grill`](../parts_printed/exhaust_fan_grill.sc) | Exhaust Filter | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 5,551.2 | `··········` | [Details](#exhaust_fan_grill) · [Img](images/exhaust_fan_grill.webp) |
| 56 | [`exhaust_filter_grill`](../parts_printed/exhaust_filter_grill.sc) | Exhaust Filter | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 8,933.7 | `··········` | [Details](#exhaust_filter_grill) · [Img](images/exhaust_filter_grill.webp) |
| 57 | [`exhaust_filter_mount`](../parts_printed/exhaust_filter_mount.sc) | Exhaust Filter | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 2,112.4 | `··········` | [Details](#exhaust_filter_mount) · [Img](images/exhaust_filter_mount.webp) |
| 58 | [`fan_grill_retainer`](../parts_printed/fan_grill_retainer.sc) | Skirts | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 3,831.6 | `··········` | [Details](#fan_grill_retainer) · [Img](images/fan_grill_retainer.webp) |
| 59 | [`panel_bottom_clip`](../parts_printed/panel_bottom_clip.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 3,144.0 | `··········` | [Details](#panel_bottom_clip) · [Img](images/panel_bottom_clip.webp) |
| 60 | [`panel_bottom_hinge`](../parts_printed/panel_bottom_hinge.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 1,406.1 | `··········` | [Details](#panel_bottom_hinge) · [Img](images/panel_bottom_hinge.webp) |
| 61 | [`panel_corner_clip_4mm`](../parts_printed/panel_corner_clip_4mm.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 2,744.6 | `··········` | [Details](#panel_corner_clip_4mm) · [Img](images/panel_corner_clip_4mm.webp) |
| 62 | [`panel_corner_clip_6mm`](../parts_printed/panel_corner_clip_6mm.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 4,082.4 | `··········` | [Details](#panel_corner_clip_6mm) · [Img](images/panel_corner_clip_6mm.webp) |
| 63 | [`panel_door_hinge_frame`](../parts_printed/panel_door_hinge_frame.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 2,247.0 | `··········` | [Details](#panel_door_hinge_frame) · [Img](images/panel_door_hinge_frame.webp) |
| 64 | [`panel_door_latch`](../parts_printed/panel_door_latch.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 3,654.3 | `··········` | [Details](#panel_door_latch) · [Img](images/panel_door_latch.webp) |
| 65 | [`panel_midspan_clip_4mm`](../parts_printed/panel_midspan_clip_4mm.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 1,803.1 | `··········` | [Details](#panel_midspan_clip_4mm) · [Img](images/panel_midspan_clip_4mm.webp) |
| 66 | [`panel_midspan_clip_6mm`](../parts_printed/panel_midspan_clip_6mm.sc) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 2,653.4 | `··········` | [Details](#panel_midspan_clip_6mm) · [Img](images/panel_midspan_clip_6mm.webp) |
| 67 | [`ssr_mount_bracket`](../parts_printed/ssr_mount_bracket.sc) | Electronics | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 7,023.4 | `··········` | [Details](#ssr_mount_bracket) · [Img](images/ssr_mount_bracket.webp) |
| 68 | [`z_belt_clip_lower`](../parts_printed/z_belt_clip_lower.sc) | Z-Assembly | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 2,440.2 | `··········` | [Details](#z_belt_clip_lower) · [Img](images/z_belt_clip_lower.webp) |
| 69 | [`z_belt_clip_upper`](../parts_printed/z_belt_clip_upper.sc) | Z-Assembly | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 2,443.1 | `··········` | [Details](#z_belt_clip_upper) · [Img](images/z_belt_clip_upper.webp) |
| 70 | [`z_belt_cover_a`](../parts_printed/z_belt_cover.sc) (`A`) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 6,276.4 | `··········` | [Details](#z_belt_cover_a) · [Img](images/z_belt_cover_a.webp) |
| 71 | [`z_belt_cover_b`](../parts_printed/z_belt_cover.sc) (`B`) | Panels | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 6,276.4 | `··········` | [Details](#z_belt_cover_b) · [Img](images/z_belt_cover_b.webp) |
| 72 | [`z_chain_guide`](../parts_printed/z_chain_guide.sc) | Gantry | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 6,383.3 | `··········` | [Details](#z_chain_guide) · [Img](images/z_chain_guide.webp) |
| 73 | [`z_chain_retainer_bracket`](../parts_printed/z_chain_retainer_bracket.sc) | Gantry | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 526.2 | `··········` | [Details](#z_chain_retainer_bracket) · [Img](images/z_chain_retainer_bracket.webp) |
| 74 | [`z_drive_main`](../parts_printed/z_drive_main.sc) | Z-Assembly | 🟢 Exact | **0.00%** | 0.0 | 0.0 | 49,016.1 | `··········` | [Details](#z_drive_main) · [Img](images/z_drive_main.webp) |

## 4-View Visual Diff Gallery

Click any part below to inspect its 4-view orthographic + isometric diff render (`ISO / FRONT / TOP / LEFT`) and localized difference regions.

<a id="front_idler_right_upper"></a>
<details open>
<summary><strong>#1 &nbsp; <code>front_idler_right_upper</code></strong> &nbsp;—&nbsp; 🔴 ≥ 1% &nbsp;|&nbsp; <strong>1.05%</strong> &nbsp;(🟥 34.3 mm³ missing · 🟩 51.8 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/front_idler_right_upper.sc`](../parts_printed/front_idler_right_upper.sc) · **Ref Vol:** `8,197.3 mm³` · **Rebuild Vol:** `8,228.5 mm³` · **Noise:** `24.7 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 11.2 | `(26.2, 50.4, 9.5)` | `1.6 × 3.6 × 5.0` |
| 🟥 Missing | 8.9 | `(23.8, 8.5, 4.5)` | `2.5 × 1.0 × 5.0` |
| 🟥 Missing | 4.1 | `(19.0, 40.9, 6.7)` | `7.3 × 17.1 × 0.7` |
| 🟥 Missing | 2.5 | `(7.9, 40.4, 8.6)` | `1.4 × 10.3 × 4.6` |
| 🟥 Missing | 2.4 | `(5.9, 7.5, 11.5)` | `6.1 × 0.9 × 0.9` |
| 🟩 Added | 14.6 | `(18.8, 4.3, 3.0)` | `9.1 × 2.9 × 2.0` |
| 🟩 Added | 12.4 | `(23.5, 4.9, 9.1)` | `3.1 × 6.9 × 5.7` |
| 🟩 Added | 6.3 | `(4.0, 4.0, 2.9)` | `3.6 × 8.0 × 1.8` |
| 🟩 Added | 4.3 | `(4.6, 1.7, 8.7)` | `9.0 × 3.3 × 6.6` |
| 🟩 Added | 3.9 | `(4.0, 38.5, 2.9)` | `3.6 × 5.0 × 1.8` |

![front_idler_right_upper 4-view 3D diff](images/front_idler_right_upper.webp)

</details>

<a id="belt_guard_a"></a>
<details open>
<summary><strong>#2 &nbsp; <code>belt_guard_a</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.98%</strong> &nbsp;(🟥 27.1 mm³ missing · 🟩 21.4 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/belt_guard.sc`](../parts_printed/belt_guard.sc) · **Ref Vol:** `4,932.8 mm³` · **Rebuild Vol:** `4,925.0 mm³` · **Noise:** `13.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 13.5 | `(2.2, 5.7, 5.7)` | `4.4 × 3.0 × 6.8` |
| 🟥 Missing | 13.5 | `(2.2, 5.7, 36.3)` | `4.4 × 3.0 × 6.9` |
| 🟩 Added | 20.8 | `(22.5, 2.1, 21.0)` | `45.1 × 4.2 × 40.9` |
| 🟩 Added | 0.6 | `(29.1, 4.0, 4.4)` | `4.3 × 0.5 × 1.7` |

![belt_guard_a 4-view 3D diff](images/belt_guard_a.webp)

</details>

<a id="front_idler_left_lower"></a>
<details open>
<summary><strong>#3 &nbsp; <code>front_idler_left_lower</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.87%</strong> &nbsp;(🟥 30.2 mm³ missing · 🟩 38.8 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/front_idler_left_lower.sc`](../parts_printed/front_idler_left_lower.sc) · **Ref Vol:** `7,920.8 mm³` · **Rebuild Vol:** `7,939.6 mm³` · **Noise:** `22.4 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 9.1 | `(27.1, 4.3, 10.8)` | `8.9 × 2.9 × 1.6` |
| 🟥 Missing | 8.9 | `(22.2, 8.5, 7.5)` | `2.5 × 1.0 × 5.0` |
| 🟥 Missing | 4.1 | `(27.0, 40.9, 5.3)` | `7.3 × 17.1 × 0.7` |
| 🟥 Missing | 2.5 | `(38.1, 40.4, 3.4)` | `1.4 × 10.3 × 4.6` |
| 🟥 Missing | 2.4 | `(40.1, 7.5, 0.5)` | `6.1 × 0.9 × 0.9` |
| 🟩 Added | 12.4 | `(22.5, 4.9, 2.9)` | `3.1 × 6.9 × 5.7` |
| 🟩 Added | 11.8 | `(10.0, 30.9, 2.5)` | `6.2 × 6.5 × 5.0` |
| 🟩 Added | 4.3 | `(41.4, 1.7, 3.3)` | `9.0 × 3.3 × 6.6` |
| 🟩 Added | 2.8 | `(29.0, 20.0, 0.2)` | `6.0 × 16.0 × 0.4` |
| 🟩 Added | 2.5 | `(33.1, 38.6, 0.2)` | `6.6 × 11.9 × 0.4` |

![front_idler_left_lower 4-view 3D diff](images/front_idler_left_lower.webp)

</details>

<a id="lrs_200_psu_bracket"></a>
<details>
<summary><strong>#4 &nbsp; <code>lrs_200_psu_bracket</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.84%</strong> &nbsp;(🟥 1.9 mm³ missing · 🟩 60.7 mm³ added) &nbsp;·&nbsp; Electronics</summary>

**Source:** [`parts_printed/lrs_200_psu_bracket.sc`](../parts_printed/lrs_200_psu_bracket.sc) · **Ref Vol:** `7,412.6 mm³` · **Rebuild Vol:** `7,470.1 mm³` · **Noise:** `17.0 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 1.9 | `(7.0, 42.8, 7.1)` | `13.7 × 0.4 × 0.7` |
| 🟩 Added | 15.6 | `(7.0, 53.2, 11.1)` | `14.0 × 23.7 × 17.0` |
| 🟩 Added | 12.1 | `(7.0, 25.1, 12.3)` | `14.0 × 46.8 × 10.7` |
| 🟩 Added | 11.6 | `(7.0, 31.5, 0.2)` | `14.0 × 63.0 × 0.4` |
| 🟩 Added | 5.1 | `(13.8, 22.7, 7.2)` | `0.4 × 28.4 × 9.3` |
| 🟩 Added | 5.1 | `(0.2, 22.7, 7.2)` | `0.4 × 28.4 × 9.3` |

![lrs_200_psu_bracket 4-view 3D diff](images/lrs_200_psu_bracket.webp)

</details>

<a id="cable_cover"></a>
<details>
<summary><strong>#5 &nbsp; <code>cable_cover</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.79%</strong> &nbsp;(🟥 11.5 mm³ missing · 🟩 45.3 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/cable_cover.sc`](../parts_printed/cable_cover.sc) · **Ref Vol:** `7,220.4 mm³` · **Rebuild Vol:** `7,260.1 mm³` · **Noise:** `57.5 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 4.0 | `(35.7, 28.3, 1.1)` | `40.0 × 27.3 × 0.8` |
| 🟥 Missing | 3.1 | `(0.9, 39.3, 23.0)` | `1.8 × 1.9 × 22.0` |
| 🟥 Missing | 2.1 | `(66.6, 8.7, 10.5)` | `6.6 × 6.7 × 2.9` |
| 🟥 Missing | 1.1 | `(1.4, 36.2, 1.1)` | `2.9 × 11.8 × 0.8` |
| 🟥 Missing | 0.7 | `(40.9, 21.2, 0.1)` | `80.0 × 40.5 × 0.2` |
| 🟩 Added | 9.8 | `(65.4, 27.2, 6.0)` | `4.7 × 2.6 × 12.0` |
| 🟩 Added | 9.5 | `(8.3, 17.6, 6.0)` | `4.4 × 3.1 × 12.0` |
| 🟩 Added | 7.3 | `(8.0, 42.5, 0.7)` | `15.4 × 1.9 × 1.4` |
| 🟩 Added | 4.3 | `(15.8, 40.0, 23.2)` | `0.6 × 1.2 × 21.6` |
| 🟩 Added | 2.4 | `(3.8, 28.4, 1.0)` | `2.4 × 4.6 × 2.0` |

![cable_cover 4-view 3D diff](images/cable_cover.webp)

</details>

<a id="endstop_pod_d2f"></a>
<details>
<summary><strong>#6 &nbsp; <code>endstop_pod_d2f</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.78%</strong> &nbsp;(🟥 61.8 mm³ missing · 🟩 9.2 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/endstop_pod_d2f.sc`](../parts_printed/endstop_pod_d2f.sc) · **Ref Vol:** `9,117.2 mm³` · **Rebuild Vol:** `9,072.7 mm³` · **Noise:** `27.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 48.6 | `(4.4, 40.7, 3.3)` | `8.8 × 8.8 × 6.6` |
| 🟥 Missing | 5.4 | `(9.2, 10.4, 7.4)` | `2.8 × 8.7 × 1.5` |
| 🟥 Missing | 4.1 | `(19.7, 10.1, 7.4)` | `2.2 × 8.2 × 1.5` |
| 🟥 Missing | 1.3 | `(23.4, 56.4, 1.5)` | `2.2 × 2.7 × 3.0` |
| 🟥 Missing | 1.0 | `(27.3, 36.4, 1.4)` | `3.6 × 1.3 × 2.7` |
| 🟩 Added | 6.4 | `(14.0, 27.6, 2.0)` | `16.3 × 18.1 × 3.9` |
| 🟩 Added | 1.3 | `(23.3, 4.8, 7.6)` | `2.6 × 2.2 × 2.0` |
| 🟩 Added | 0.7 | `(8.8, 3.0, 0.7)` | `2.6 × 2.6 × 1.5` |
| 🟩 Added | 0.7 | `(3.0, 55.0, 0.7)` | `2.6 × 2.6 × 1.5` |

![endstop_pod_d2f 4-view 3D diff](images/endstop_pod_d2f.webp)

</details>

<a id="front_idler_right_lower"></a>
<details>
<summary><strong>#7 &nbsp; <code>front_idler_right_lower</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.72%</strong> &nbsp;(🟥 24.7 mm³ missing · 🟩 93.2 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/front_idler_right_lower.sc`](../parts_printed/front_idler_right_lower.sc) · **Ref Vol:** `16,335.1 mm³` · **Rebuild Vol:** `16,414.3 mm³` · **Noise:** `20.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 8.9 | `(18.9, 4.3, 20.8)` | `8.8 × 2.8 × 1.6` |
| 🟥 Missing | 8.9 | `(23.8, 8.5, 17.5)` | `2.5 × 1.0 × 5.0` |
| 🟥 Missing | 2.4 | `(5.9, 7.5, 0.5)` | `6.1 × 0.9 × 0.9` |
| 🟥 Missing | 2.4 | `(7.7, 35.7, 8.0)` | `0.6 × 0.6 × 14.0` |
| 🟥 Missing | 2.1 | `(36.0, 28.3, 5.5)` | `5.0 × 1.3 × 1.0` |
| 🟩 Added | 31.4 | `(18.9, 41.3, 18.8)` | `3.0 × 13.3 × 2.4` |
| 🟩 Added | 12.4 | `(23.5, 4.9, 2.8)` | `3.1 × 6.9 × 5.6` |
| 🟩 Added | 11.8 | `(36.0, 30.9, 2.5)` | `6.2 × 6.5 × 5.0` |
| 🟩 Added | 6.4 | `(11.8, 0.5, 15.0)` | `4.5 × 1.0 × 5.2` |
| 🟩 Added | 6.3 | `(4.0, 4.0, 19.1)` | `3.6 × 8.0 × 1.8` |

![front_idler_right_lower 4-view 3D diff](images/front_idler_right_lower.webp)

</details>

<a id="mini12864_case_front_insert"></a>
<details>
<summary><strong>#8 &nbsp; <code>mini12864_case_front_insert</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.68%</strong> &nbsp;(🟥 36.0 mm³ missing · 🟩 23.9 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/mini12864_case_front_insert.sc`](../parts_printed/mini12864_case_front_insert.sc) · **Ref Vol:** `8,837.4 mm³` · **Rebuild Vol:** `8,818.0 mm³` · **Noise:** `16.3 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 13.6 | `(102.4, 1.0, 2.9)` | `13.0 × 2.0 × 5.9` |
| 🟥 Missing | 13.5 | `(6.4, 1.0, 2.9)` | `12.7 × 2.0 × 5.9` |
| 🟥 Missing | 3.5 | `(87.5, 2.9, 7.9)` | `2.0 × 0.3 × 9.0` |
| 🟥 Missing | 3.5 | `(94.5, 2.9, 7.9)` | `2.0 × 0.3 × 9.0` |
| 🟥 Missing | 0.9 | `(92.6, 2.2, 6.3)` | `1.9 × 0.8 × 1.9` |
| 🟩 Added | 7.0 | `(54.5, 6.6, 0.2)` | `90.3 × 0.5 × 0.4` |
| 🟩 Added | 6.8 | `(71.6, 4.9, 9.1)` | `48.5 × 3.8 × 15.0` |
| 🟩 Added | 4.0 | `(105.8, 4.8, 22.3)` | `6.5 × 4.0 × 44.6` |
| 🟩 Added | 4.0 | `(3.2, 4.8, 22.3)` | `6.5 × 4.0 × 44.6` |
| 🟩 Added | 2.1 | `(91.0, 2.2, 20.9)` | `17.5 × 0.7 × 27.9` |

![mini12864_case_front_insert 4-view 3D diff](images/mini12864_case_front_insert.webp)

</details>

<a id="front_idler_left_upper"></a>
<details>
<summary><strong>#9 &nbsp; <code>front_idler_left_upper</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.65%</strong> &nbsp;(🟥 45.9 mm³ missing · 🟩 61.7 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/front_idler_left_upper.sc`](../parts_printed/front_idler_left_upper.sc) · **Ref Vol:** `16,641.3 mm³` · **Rebuild Vol:** `16,670.5 mm³` · **Noise:** `22.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 11.3 | `(19.9, 50.4, 18.8)` | `1.7 × 3.6 × 5.7` |
| 🟥 Missing | 8.9 | `(22.2, 8.5, 4.1)` | `2.5 × 1.0 × 5.0` |
| 🟥 Missing | 7.0 | `(21.5, 15.6, 21.1)` | `0.9 × 17.9 × 0.9` |
| 🟥 Missing | 4.8 | `(27.1, 46.8, 0.8)` | `2.8 × 2.0 × 1.6` |
| 🟥 Missing | 4.8 | `(27.1, 35.7, 0.8)` | `2.8 × 2.0 × 1.6` |
| 🟩 Added | 14.9 | `(27.2, 4.4, 2.6)` | `9.2 × 3.0 × 2.0` |
| 🟩 Added | 12.4 | `(22.5, 4.9, 18.8)` | `3.1 × 6.9 × 5.6` |
| 🟩 Added | 6.4 | `(34.2, 0.5, 6.6)` | `4.5 × 1.0 × 5.2` |
| 🟩 Added | 4.3 | `(41.5, 1.7, 18.3)` | `8.9 × 3.3 × 6.6` |
| 🟩 Added | 3.2 | `(35.6, 0.5, 5.3)` | `2.8 × 1.0 × 2.6` |

![front_idler_left_upper 4-view 3D diff](images/front_idler_left_upper.webp)

</details>

<a id="wago_221_415_mount_3x5"></a>
<details>
<summary><strong>#10 &nbsp; <code>wago_221_415_mount_3x5</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.57%</strong> &nbsp;(🟥 9.3 mm³ missing · 🟩 45.3 mm³ added) &nbsp;·&nbsp; Electronics</summary>

**Source:** [`parts_printed/wago_221_415_mount_3x5.sc`](../parts_printed/wago_221_415_mount_3x5.sc) · **Ref Vol:** `9,595.9 mm³` · **Rebuild Vol:** `9,638.6 mm³` · **Noise:** `12.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 3.1 | `(31.5, 18.5, 1.8)` | `29.4 × 0.5 × 0.5` |
| 🟥 Missing | 3.1 | `(63.4, 18.5, 1.8)` | `29.4 × 0.5 × 0.5` |
| 🟥 Missing | 3.1 | `(95.3, 18.5, 1.8)` | `29.4 × 0.5 × 0.5` |
| 🟩 Added | 7.3 | `(63.4, 8.8, 12.0)` | `121.5 × 17.6 × 0.4` |
| 🟩 Added | 6.1 | `(110.2, 11.5, 8.6)` | `0.3 × 15.0 × 3.3` |
| 🟩 Added | 6.1 | `(16.6, 11.5, 8.6)` | `0.3 × 15.0 × 3.3` |
| 🟩 Added | 5.8 | `(48.6, 11.5, 8.6)` | `0.3 × 15.0 × 3.3` |
| 🟩 Added | 5.8 | `(78.2, 11.5, 8.6)` | `0.3 × 15.0 × 3.3` |

![wago_221_415_mount_3x5 4-view 3D diff](images/wago_221_415_mount_3x5.webp)

</details>

<a id="pcb_din_clip_v2"></a>
<details>
<summary><strong>#11 &nbsp; <code>pcb_din_clip_v2</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.55%</strong> &nbsp;(🟥 1.0 mm³ missing · 🟩 20.3 mm³ added) &nbsp;·&nbsp; Electronics</summary>

**Source:** [`parts_printed/pcb_din_clip_v2.sc`](../parts_printed/pcb_din_clip_v2.sc) · **Ref Vol:** `3,867.7 mm³` · **Rebuild Vol:** `3,888.5 mm³` · **Noise:** `6.5 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 1.0 | `(4.0, 48.4, 8.4)` | `8.0 × 0.8 × 0.8` |
| 🟩 Added | 10.1 | `(7.1, 61.1, 3.7)` | `1.9 × 1.9 × 7.4` |
| 🟩 Added | 10.1 | `(0.9, 61.1, 3.7)` | `1.9 × 1.9 × 7.4` |

![pcb_din_clip_v2 4-view 3D diff](images/pcb_din_clip_v2.webp)

</details>

<a id="spool_holder"></a>
<details>
<summary><strong>#12 &nbsp; <code>spool_holder</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.53%</strong> &nbsp;(🟥 12.9 mm³ missing · 🟩 81.0 mm³ added) &nbsp;·&nbsp; Spool Holder</summary>

**Source:** [`parts_printed/spool_holder.sc`](../parts_printed/spool_holder.sc) · **Ref Vol:** `17,812.7 mm³` · **Rebuild Vol:** `17,887.6 mm³` · **Noise:** `14.9 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 1.6 | `(9.1, 16.7, 33.0)` | `2.2 × 1.5 × 2.9` |
| 🟥 Missing | 1.6 | `(9.1, 16.7, 12.4)` | `2.2 × 1.5 × 2.9` |
| 🟥 Missing | 1.6 | `(3.9, 90.3, 12.4)` | `2.2 × 1.5 × 2.9` |
| 🟥 Missing | 1.6 | `(3.9, 90.3, 33.0)` | `2.2 × 1.5 × 2.9` |
| 🟥 Missing | 1.6 | `(9.1, 90.3, 33.0)` | `2.2 × 1.5 × 2.9` |
| 🟩 Added | 28.6 | `(3.7, 42.0, 22.7)` | `7.4 × 48.0 × 11.8` |
| 🟩 Added | 16.2 | `(0.2, 49.0, 22.7)` | `0.4 × 98.0 × 45.4` |
| 🟩 Added | 14.8 | `(12.8, 52.0, 22.7)` | `0.4 × 92.0 × 45.4` |
| 🟩 Added | 4.8 | `(12.8, 29.0, 22.7)` | `0.4 × 22.8 × 11.8` |
| 🟩 Added | 4.4 | `(0.2, 81.0, 22.7)` | `0.4 × 20.8 × 11.8` |

![spool_holder 4-view 3D diff](images/spool_holder.webp)

</details>

<a id="xy_joint_cable_bridge_2hole"></a>
<details>
<summary><strong>#13 &nbsp; <code>xy_joint_cable_bridge_2hole</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.52%</strong> &nbsp;(🟥 27.7 mm³ missing · 🟩 16.7 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/xy_joint_cable_bridge_2hole.sc`](../parts_printed/xy_joint_cable_bridge_2hole.sc) · **Ref Vol:** `8,476.3 mm³` · **Rebuild Vol:** `8,463.0 mm³` · **Noise:** `37.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 13.6 | `(1.3, 22.5, 0.4)` | `2.5 × 42.5 × 0.9` |
| 🟥 Missing | 10.2 | `(16.0, 35.3, 4.6)` | `4.3 × 5.1 × 3.3` |
| 🟥 Missing | 2.6 | `(35.2, 64.2, 15.8)` | `1.6 × 3.8 × 1.6` |
| 🟥 Missing | 1.2 | `(2.5, 30.8, 13.1)` | `5.0 × 6.9 × 3.8` |
| 🟩 Added | 5.2 | `(38.5, 47.7, 17.5)` | `5.0 × 6.8 × 6.9` |
| 🟩 Added | 2.9 | `(31.1, 57.4, 1.5)` | `6.6 × 9.5 × 3.0` |
| 🟩 Added | 2.8 | `(22.7, 45.1, 0.2)` | `13.8 × 10.3 × 0.4` |
| 🟩 Added | 1.5 | `(10.9, 29.9, 3.3)` | `9.7 × 5.9 × 1.9` |
| 🟩 Added | 1.4 | `(40.7, 65.0, 17.4)` | `0.7 × 2.4 × 7.0` |

![xy_joint_cable_bridge_2hole 4-view 3D diff](images/xy_joint_cable_bridge_2hole.webp)

</details>

<a id="z_tensioner_9mm"></a>
<details>
<summary><strong>#14 &nbsp; <code>z_tensioner_9mm</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.47%</strong> &nbsp;(🟥 15.8 mm³ missing · 🟩 28.0 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_tensioner_9mm.sc`](../parts_printed/z_tensioner_9mm.sc) · **Ref Vol:** `9,368.6 mm³` · **Rebuild Vol:** `9,379.3 mm³` · **Noise:** `13.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 4.5 | `(0.8, 26.5, 18.7)` | `1.6 × 6.9 × 34.0` |
| 🟥 Missing | 4.5 | `(0.8, 3.5, 18.7)` | `1.6 × 6.9 × 33.9` |
| 🟥 Missing | 1.7 | `(14.0, 20.5, 16.3)` | `2.7 × 4.8 × 1.6` |
| 🟥 Missing | 1.7 | `(14.0, 9.5, 16.3)` | `2.7 × 4.8 × 1.5` |
| 🟥 Missing | 0.8 | `(0.3, 21.9, 31.7)` | `0.7 × 0.7 × 7.8` |
| 🟩 Added | 4.9 | `(3.0, 15.0, 35.7)` | `6.0 × 14.4 × 0.7` |
| 🟩 Added | 4.0 | `(17.7, 15.0, 17.6)` | `0.7 × 16.4 × 3.8` |
| 🟩 Added | 3.4 | `(11.1, 15.0, 18.0)` | `3.9 × 7.3 × 2.4` |
| 🟩 Added | 2.7 | `(0.2, 15.0, 10.1)` | `0.4 × 16.6 × 12.7` |
| 🟩 Added | 2.6 | `(11.6, 0.4, 26.0)` | `12.6 × 0.8 × 1.7` |

![z_tensioner_9mm 4-view 3D diff](images/z_tensioner_9mm.webp)

</details>

<a id="tensioner"></a>
<details>
<summary><strong>#15 &nbsp; <code>tensioner</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.40%</strong> &nbsp;(🟥 26.7 mm³ missing · 🟩 5.8 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/tensioner.sc`](../parts_printed/tensioner.sc) · **Ref Vol:** `8,212.6 mm³` · **Rebuild Vol:** `8,190.4 mm³` · **Noise:** `3.0 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 13.4 | `(19.3, 15.5, 40.0)` | `9.3 × 4.9 × 5.9` |
| 🟥 Missing | 13.3 | `(19.3, 15.5, 5.0)` | `9.3 × 4.9 × 5.9` |
| 🟩 Added | 2.5 | `(24.5, 15.7, 5.4)` | `1.1 × 4.6 × 4.9` |
| 🟩 Added | 2.5 | `(24.5, 15.6, 39.7)` | `1.1 × 4.6 × 4.9` |
| 🟩 Added | 0.9 | `(21.0, 0.2, 17.5)` | `4.3 × 0.4 × 4.3` |

![tensioner 4-view 3D diff](images/tensioner.webp)

</details>

<a id="octopus_bracket"></a>
<details>
<summary><strong>#16 &nbsp; <code>octopus_bracket</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.36%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 13.6 mm³ added) &nbsp;·&nbsp; Electronics</summary>

**Source:** [`parts_printed/octopus_bracket.sc`](../parts_printed/octopus_bracket.sc) · **Ref Vol:** `3,779.3 mm³` · **Rebuild Vol:** `3,794.2 mm³` · **Noise:** `1.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 2.1 | `(2.0, 48.3, 3.0)` | `2.6 × 83.6 × 0.4` |
| 🟩 Added | 2.0 | `(5.5, 48.4, 3.2)` | `3.1 × 2.8 × 0.4` |
| 🟩 Added | 2.0 | `(5.5, 57.2, 3.2)` | `3.1 × 2.8 × 0.4` |
| 🟩 Added | 1.8 | `(5.6, 42.2, 3.2)` | `3.0 × 2.6 × 0.4` |
| 🟩 Added | 1.7 | `(5.5, 39.2, 3.2)` | `3.1 × 2.5 × 0.4` |

![octopus_bracket 4-view 3D diff](images/octopus_bracket.webp)

</details>

<a id="xy_joint_left_lower"></a>
<details>
<summary><strong>#17 &nbsp; <code>xy_joint_left_lower</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.35%</strong> &nbsp;(🟥 57.8 mm³ missing · 🟩 99.4 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/xy_joint_left_lower.sc`](../parts_printed/xy_joint_left_lower.sc) · **Ref Vol:** `44,397.8 mm³` · **Rebuild Vol:** `44,453.5 mm³` · **Noise:** `23.7 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 20.4 | `(40.8, 1.0, 15.9)` | `14.2 × 2.1 × 6.3` |
| 🟥 Missing | 19.2 | `(37.6, 45.9, 29.0)` | `3.1 × 1.2 × 10.0` |
| 🟥 Missing | 7.5 | `(54.5, 23.4, 28.6)` | `1.6 × 8.9 × 10.8` |
| 🟥 Missing | 6.1 | `(37.6, 27.3, 23.9)` | `30.5 × 25.1 × 0.7` |
| 🟥 Missing | 4.6 | `(42.4, 8.4, 6.5)` | `4.9 × 4.9 × 7.1` |
| 🟩 Added | 45.9 | `(51.3, 25.0, 7.1)` | `8.0 × 46.0 × 14.3` |
| 🟩 Added | 27.6 | `(37.7, 21.5, 28.5)` | `34.2 × 42.9 × 11.1` |
| 🟩 Added | 6.7 | `(47.2, 38.0, 24.5)` | `16.2 × 5.8 × 1.0` |
| 🟩 Added | 6.3 | `(42.4, 8.4, 7.0)` | `5.4 × 5.4 × 8.1` |
| 🟩 Added | 3.1 | `(54.8, 20.9, 25.9)` | `0.9 × 2.2 × 3.8` |

![xy_joint_left_lower 4-view 3D diff](images/xy_joint_left_lower.webp)

</details>

<a id="rs25_psu_bracket"></a>
<details>
<summary><strong>#18 &nbsp; <code>rs25_psu_bracket</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.35%</strong> &nbsp;(🟥 3.0 mm³ missing · 🟩 16.8 mm³ added) &nbsp;·&nbsp; Electronics</summary>

**Source:** [`parts_printed/rs25_psu_bracket.sc`](../parts_printed/rs25_psu_bracket.sc) · **Ref Vol:** `5,637.8 mm³` · **Rebuild Vol:** `5,646.9 mm³` · **Noise:** `13.9 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 1.5 | `(5.0, 43.6, 7.0)` | `10.0 × 0.8 × 1.0` |
| 🟥 Missing | 0.5 | `(6.0, 31.3, 11.8)` | `2.2 × 1.5 × 0.5` |
| 🟥 Missing | 0.5 | `(5.0, 10.9, 12.1)` | `10.0 × 0.7 × 0.7` |
| 🟥 Missing | 0.5 | `(5.0, 53.4, 12.1)` | `10.0 × 0.7 × 0.7` |
| 🟩 Added | 2.5 | `(5.0, 13.8, 16.1)` | `10.0 × 5.4 × 3.0` |
| 🟩 Added | 1.6 | `(5.0, 60.0, 11.8)` | `7.3 × 7.3 × 0.4` |
| 🟩 Added | 1.6 | `(5.0, 5.1, 11.2)` | `7.3 × 7.2 × 1.7` |
| 🟩 Added | 1.5 | `(0.2, 51.9, 13.2)` | `0.4 × 5.8 × 12.8` |
| 🟩 Added | 1.5 | `(9.8, 51.9, 13.2)` | `0.4 × 5.8 × 12.8` |

![rs25_psu_bracket 4-view 3D diff](images/rs25_psu_bracket.webp)

</details>

<a id="side_skirt_a_350"></a>
<details>
<summary><strong>#19 &nbsp; <code>side_skirt_a_350</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.35%</strong> &nbsp;(🟥 98.3 mm³ missing · 🟩 25.8 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/skirt_side.sc`](../parts_printed/skirt_side.sc) (config `A_350`) · **Ref Vol:** `35,758.3 mm³` · **Rebuild Vol:** `35,644.2 mm³` · **Noise:** `177.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 34.1 | `(11.7, 105.5, 17.7)` | `16.6 × 22.3 × 25.2` |
| 🟥 Missing | 22.9 | `(15.8, 8.7, 32.0)` | `8.4 × 2.4 × 7.4` |
| 🟥 Missing | 12.6 | `(11.7, 5.4, 6.9)` | `16.6 × 2.1 × 3.6` |
| 🟥 Missing | 11.3 | `(12.1, 6.4, 48.6)` | `15.9 × 3.9 × 6.7` |
| 🟥 Missing | 10.1 | `(11.7, 95.1, 56.3)` | `16.6 × 1.5 × 9.1` |
| 🟩 Added | 5.6 | `(10.0, 4.8, 18.5)` | `20.0 × 5.5 × 20.9` |
| 🟩 Added | 4.8 | `(10.0, 0.4, 65.2)` | `20.0 × 0.9 × 1.4` |
| 🟩 Added | 2.9 | `(5.7, 4.1, 49.8)` | `11.5 × 4.1 × 2.4` |
| 🟩 Added | 1.9 | `(10.0, 0.4, 4.8)` | `20.0 × 0.9 × 1.4` |
| 🟩 Added | 1.7 | `(19.8, 96.1, 41.0)` | `0.4 × 0.4 × 22.6` |

![side_skirt_a_350 4-view 3D diff](images/side_skirt_a_350.webp)

</details>

<a id="side_skirt_b_350"></a>
<details>
<summary><strong>#20 &nbsp; <code>side_skirt_b_350</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.35%</strong> &nbsp;(🟥 98.3 mm³ missing · 🟩 25.8 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/skirt_side.sc`](../parts_printed/skirt_side.sc) (config `B_350`) · **Ref Vol:** `35,758.1 mm³` · **Rebuild Vol:** `35,644.2 mm³` · **Noise:** `177.0 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 34.1 | `(11.7, 13.5, 17.7)` | `16.6 × 22.3 × 25.2` |
| 🟥 Missing | 22.9 | `(15.8, 110.3, 32.0)` | `8.4 × 2.4 × 7.4` |
| 🟥 Missing | 12.6 | `(11.7, 113.6, 6.9)` | `16.6 × 2.1 × 3.6` |
| 🟥 Missing | 11.3 | `(12.1, 112.6, 48.6)` | `15.9 × 3.9 × 6.7` |
| 🟥 Missing | 10.1 | `(11.7, 23.9, 56.3)` | `16.6 × 1.5 × 9.1` |
| 🟩 Added | 5.6 | `(10.0, 114.2, 18.5)` | `20.0 × 5.5 × 20.9` |
| 🟩 Added | 4.8 | `(10.0, 118.6, 65.2)` | `20.0 × 0.9 × 1.4` |
| 🟩 Added | 2.9 | `(5.7, 114.9, 49.8)` | `11.5 × 4.1 × 2.4` |
| 🟩 Added | 1.9 | `(10.0, 118.6, 4.8)` | `20.0 × 0.9 × 1.4` |
| 🟩 Added | 1.7 | `(19.8, 22.9, 41.0)` | `0.4 × 0.4 × 22.6` |

![side_skirt_b_350 4-view 3D diff](images/side_skirt_b_350.webp)

</details>

<a id="a_drive_frame_lower"></a>
<details>
<summary><strong>#21 &nbsp; <code>a_drive_frame_lower</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.35%</strong> &nbsp;(🟥 37.9 mm³ missing · 🟩 49.2 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/a_drive_frame_lower.sc`](../parts_printed/a_drive_frame_lower.sc) · **Ref Vol:** `25,166.9 mm³` · **Rebuild Vol:** `25,175.7 mm³` · **Noise:** `22.6 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 19.0 | `(17.0, 21.1, 7.9)` | `5.0 × 13.1 × 3.4` |
| 🟥 Missing | 7.3 | `(36.1, 14.7, 5.7)` | `3.2 × 10.5 × 1.4` |
| 🟥 Missing | 4.3 | `(86.2, 5.9, 5.7)` | `5.3 × 4.2 × 1.5` |
| 🟥 Missing | 2.8 | `(16.3, 26.3, 5.3)` | `7.6 × 10.7 × 0.7` |
| 🟥 Missing | 1.6 | `(52.4, 40.4, 5.5)` | `3.8 × 1.7 × 1.0` |
| 🟩 Added | 8.3 | `(72.5, 9.0, 13.3)` | `4.0 × 2.5 × 3.4` |
| 🟩 Added | 8.3 | `(75.3, 8.0, 13.3)` | `3.9 × 3.0 × 3.4` |
| 🟩 Added | 7.1 | `(76.7, 49.1, 10.1)` | `3.2 × 3.7 × 9.9` |
| 🟩 Added | 5.8 | `(87.2, 45.5, 2.6)` | `5.4 × 5.4 × 4.7` |
| 🟩 Added | 5.4 | `(50.2, 45.5, 2.6)` | `5.1 × 5.1 × 4.7` |

![a_drive_frame_lower 4-view 3D diff](images/a_drive_frame_lower.webp)

</details>

<a id="a_drive_frame_upper"></a>
<details>
<summary><strong>#22 &nbsp; <code>a_drive_frame_upper</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.34%</strong> &nbsp;(🟥 53.0 mm³ missing · 🟩 29.9 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/a_drive_frame_upper.sc`](../parts_printed/a_drive_frame_upper.sc) · **Ref Vol:** `24,048.0 mm³` · **Rebuild Vol:** `24,027.2 mm³` · **Noise:** `18.6 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 19.0 | `(17.0, 24.1, 7.1)` | `5.0 × 13.1 × 3.4` |
| 🟥 Missing | 18.4 | `(71.8, 54.6, 1.5)` | `10.4 × 2.9 × 2.9` |
| 🟥 Missing | 7.3 | `(36.1, 17.7, 9.3)` | `3.2 × 10.5 × 1.4` |
| 🟥 Missing | 4.6 | `(85.9, 8.8, 9.3)` | `6.0 × 4.3 × 1.5` |
| 🟥 Missing | 2.8 | `(16.3, 29.3, 9.7)` | `7.6 × 10.7 × 0.8` |
| 🟩 Added | 8.3 | `(71.7, 12.2, 1.7)` | `4.0 × 2.4 × 3.3` |
| 🟩 Added | 8.2 | `(74.5, 11.3, 1.7)` | `3.9 × 2.8 × 3.3` |
| 🟩 Added | 4.1 | `(27.5, 20.4, 10.3)` | `15.4 × 13.0 × 0.7` |
| 🟩 Added | 2.2 | `(37.7, 12.9, 12.5)` | `3.3 × 1.7 × 5.1` |
| 🟩 Added | 2.2 | `(18.1, 24.1, 8.2)` | `2.7 × 11.6 × 1.8` |

![a_drive_frame_upper 4-view 3D diff](images/a_drive_frame_upper.webp)

</details>

<a id="b_drive_frame_lower"></a>
<details>
<summary><strong>#23 &nbsp; <code>b_drive_frame_lower</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.34%</strong> &nbsp;(🟥 22.9 mm³ missing · 🟩 55.4 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/b_drive_frame_lower.sc`](../parts_printed/b_drive_frame_lower.sc) · **Ref Vol:** `23,234.1 mm³` · **Rebuild Vol:** `23,267.6 mm³` · **Noise:** `15.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 15.9 | `(44.2, 51.6, 13.5)` | `10.3 × 2.8 × 2.8` |
| 🟥 Missing | 4.3 | `(29.8, 5.9, 5.7)` | `5.3 × 4.2 × 1.5` |
| 🟥 Missing | 1.0 | `(28.8, 45.5, 0.3)` | `5.6 × 5.6 × 0.7` |
| 🟥 Missing | 1.0 | `(65.8, 45.5, 0.3)` | `5.6 × 5.6 × 0.7` |
| 🟥 Missing | 0.7 | `(33.6, 5.0, 0.3)` | `5.8 × 0.7 × 0.7` |
| 🟩 Added | 22.1 | `(57.6, 7.7, 2.5)` | `44.1 × 6.7 × 5.0` |
| 🟩 Added | 8.3 | `(41.5, 8.3, 13.3)` | `3.9 × 2.8 × 3.4` |
| 🟩 Added | 8.3 | `(44.3, 9.2, 13.3)` | `4.1 × 2.4 × 3.4` |
| 🟩 Added | 5.8 | `(65.8, 45.5, 2.6)` | `5.4 × 5.4 × 4.7` |
| 🟩 Added | 5.8 | `(28.8, 45.5, 2.6)` | `5.4 × 5.4 × 4.7` |

![b_drive_frame_lower 4-view 3D diff](images/b_drive_frame_lower.webp)

</details>

<a id="z_tensioner_bracket"></a>
<details>
<summary><strong>#24 &nbsp; <code>z_tensioner_bracket</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.32%</strong> &nbsp;(🟥 11.7 mm³ missing · 🟩 40.3 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_tensioner_bracket.sc`](../parts_printed/z_tensioner_bracket.sc) · **Ref Vol:** `16,429.0 mm³` · **Rebuild Vol:** `16,456.3 mm³` · **Noise:** `9.6 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 5.9 | `(4.6, 28.8, 13.4)` | `7.2 × 30.4 × 9.9` |
| 🟥 Missing | 2.1 | `(25.5, 0.5, 10.0)` | `1.0 × 1.0 × 5.6` |
| 🟥 Missing | 1.9 | `(18.9, 42.3, 4.1)` | `0.6 × 3.4 × 8.2` |
| 🟥 Missing | 1.9 | `(18.9, 15.4, 4.1)` | `0.6 × 3.4 × 8.2` |
| 🟩 Added | 11.0 | `(16.0, 3.0, 10.0)` | `20.0 × 6.0 × 5.9` |
| 🟩 Added | 10.2 | `(13.7, 28.8, 10.5)` | `11.0 × 30.4 × 5.6` |
| 🟩 Added | 5.8 | `(25.7, 20.8, 15.1)` | `0.6 × 11.4 × 4.7` |
| 🟩 Added | 5.8 | `(25.7, 36.9, 15.1)` | `0.6 × 11.4 × 4.7` |
| 🟩 Added | 2.9 | `(0.5, 48.4, 10.0)` | `1.0 × 8.6 × 5.8` |

![z_tensioner_bracket 4-view 3D diff](images/z_tensioner_bracket.webp)

</details>

<a id="exhaust_filter_housing"></a>
<details>
<summary><strong>#25 &nbsp; <code>exhaust_filter_housing</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.28%</strong> &nbsp;(🟥 43.7 mm³ missing · 🟩 152.6 mm³ added) &nbsp;·&nbsp; Exhaust Filter</summary>

**Source:** [`parts_printed/exhaust_filter_housing.sc`](../parts_printed/exhaust_filter_housing.sc) · **Ref Vol:** `69,143.0 mm³` · **Rebuild Vol:** `69,233.8 mm³` · **Noise:** `65.6 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 18.9 | `(77.4, 39.9, 128.9)` | `9.6 × 9.3 × 9.6` |
| 🟥 Missing | 7.8 | `(14.0, 39.5, 46.8)` | `3.7 × 5.0 × 3.6` |
| 🟥 Missing | 7.8 | `(140.8, 39.5, 46.8)` | `3.7 × 5.0 × 3.6` |
| 🟥 Missing | 4.0 | `(11.3, 11.4, 137.8)` | `2.5 × 4.8 × 6.0` |
| 🟥 Missing | 4.0 | `(143.5, 11.4, 137.8)` | `2.5 × 4.8 × 6.0` |
| 🟩 Added | 44.6 | `(5.6, 9.1, 137.8)` | `11.0 × 16.2 × 11.7` |
| 🟩 Added | 44.6 | `(149.2, 9.1, 137.8)` | `11.0 × 16.2 × 11.7` |
| 🟩 Added | 19.2 | `(77.4, 40.0, 128.9)` | `9.9 × 9.4 × 9.9` |
| 🟩 Added | 11.5 | `(116.5, 10.0, 8.3)` | `9.7 × 14.5 × 16.3` |
| 🟩 Added | 11.4 | `(38.3, 10.0, 8.3)` | `9.7 × 14.5 × 16.3` |

![exhaust_filter_housing 4-view 3D diff](images/exhaust_filter_housing.webp)

</details>

<a id="b_drive_frame_upper"></a>
<details>
<summary><strong>#26 &nbsp; <code>b_drive_frame_upper</code></strong> &nbsp;—&nbsp; 🟡 < 1% &nbsp;|&nbsp; <strong>0.26%</strong> &nbsp;(🟥 9.3 mm³ missing · 🟩 52.6 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/b_drive_frame_upper.sc`](../parts_printed/b_drive_frame_upper.sc) · **Ref Vol:** `24,021.0 mm³` · **Rebuild Vol:** `24,072.2 mm³` · **Noise:** `13.2 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 4.6 | `(30.1, 8.8, 9.3)` | `6.0 × 4.3 × 1.5` |
| 🟥 Missing | 2.3 | `(79.9, 14.1, 9.3)` | `3.2 × 3.1 × 1.5` |
| 🟥 Missing | 1.6 | `(63.6, 43.4, 9.5)` | `3.8 × 1.7 × 1.0` |
| 🟥 Missing | 0.7 | `(33.3, 8.0, 14.7)` | `6.5 × 0.7 × 0.6` |
| 🟩 Added | 22.0 | `(57.6, 10.7, 12.5)` | `44.0 × 6.7 × 5.0` |
| 🟩 Added | 8.3 | `(40.8, 11.0, 1.7)` | `3.8 × 3.0 × 3.3` |
| 🟩 Added | 8.2 | `(43.5, 12.0, 1.7)` | `4.0 × 2.5 × 3.3` |
| 🟩 Added | 7.1 | `(39.3, 52.1, 4.9)` | `3.2 × 3.7 × 9.9` |
| 🟩 Added | 7.0 | `(59.0, 33.5, 9.9)` | `23.5 × 24.5 × 2.8` |

![b_drive_frame_upper 4-view 3D diff](images/b_drive_frame_upper.webp)

</details>

<a id="mini12864_case_rear"></a>
<details>
<summary><strong>#27 &nbsp; <code>mini12864_case_rear</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.24%</strong> &nbsp;(🟥 26.7 mm³ missing · 🟩 11.1 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/mini12864_case_rear.sc`](../parts_printed/mini12864_case_rear.sc) · **Ref Vol:** `15,533.7 mm³` · **Rebuild Vol:** `15,520.2 mm³` · **Noise:** `6.6 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 13.4 | `(83.8, 8.9, 54.5)` | `5.3 × 5.3 × 5.4` |
| 🟥 Missing | 13.4 | `(33.2, 8.9, 54.5)` | `5.3 × 5.3 × 5.4` |
| 🟩 Added | 8.9 | `(71.3, 11.4, 16.1)` | `45.8 × 0.4 × 13.8` |
| 🟩 Added | 2.2 | `(81.2, 5.0, 68.2)` | `0.7 × 6.6 × 7.3` |

![mini12864_case_rear 4-view 3D diff](images/mini12864_case_rear.webp)

</details>

<a id="keystone_blank_insert"></a>
<details>
<summary><strong>#28 &nbsp; <code>keystone_blank_insert</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.21%</strong> &nbsp;(🟥 2.9 mm³ missing · 🟩 1.8 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/keystone_blank_insert.sc`](../parts_printed/keystone_blank_insert.sc) · **Ref Vol:** `2,253.5 mm³` · **Rebuild Vol:** `2,253.1 mm³` · **Noise:** `1.5 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 2.9 | `(7.3, 11.2, 21.0)` | `14.7 × 0.5 × 0.8` |
| 🟩 Added | 1.8 | `(7.3, 11.5, 18.0)` | `14.7 × 1.1 × 0.5` |

![keystone_blank_insert 4-view 3D diff](images/keystone_blank_insert.webp)

</details>

<a id="power_inlet_filtered"></a>
<details>
<summary><strong>#29 &nbsp; <code>power_inlet_filtered</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.19%</strong> &nbsp;(🟥 36.1 mm³ missing · 🟩 40.7 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/power_inlet_filtered.sc`](../parts_printed/power_inlet_filtered.sc) · **Ref Vol:** `41,168.2 mm³` · **Rebuild Vol:** `41,180.6 mm³` · **Noise:** `27.9 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 6.5 | `(114.3, 11.8, 60.3)` | `1.5 × 9.6 × 1.4` |
| 🟥 Missing | 5.6 | `(117.3, 10.9, 2.8)` | `1.5 × 7.9 × 5.4` |
| 🟥 Missing | 5.6 | `(0.7, 10.9, 2.8)` | `1.5 × 7.9 × 5.4` |
| 🟥 Missing | 5.3 | `(28.2, 7.2, 17.3)` | `2.3 × 6.4 × 2.1` |
| 🟥 Missing | 4.1 | `(35.2, 8.0, 51.2)` | `12.6 × 2.0 × 9.8` |
| 🟩 Added | 24.0 | `(108.4, 5.7, 15.8)` | `12.8 × 3.3 × 4.8` |
| 🟩 Added | 4.3 | `(88.0, 7.2, 14.0)` | `22.0 × 0.3 × 1.2` |
| 🟩 Added | 4.3 | `(63.0, 7.2, 14.0)` | `22.0 × 0.3 × 1.2` |
| 🟩 Added | 1.8 | `(75.5, 7.2, 52.3)` | `7.9 × 0.5 × 1.9` |
| 🟩 Added | 1.8 | `(100.5, 7.2, 52.3)` | `7.9 × 0.5 × 1.9` |

![power_inlet_filtered 4-view 3D diff](images/power_inlet_filtered.webp)

</details>

<a id="z_joint_lower"></a>
<details>
<summary><strong>#30 &nbsp; <code>z_joint_lower</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.15%</strong> &nbsp;(🟥 6.4 mm³ missing · 🟩 10.3 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_joint_lower.sc`](../parts_printed/z_joint_lower.sc) · **Ref Vol:** `10,775.2 mm³` · **Rebuild Vol:** `10,769.3 mm³` · **Noise:** `16.3 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 5.8 | `(10.3, 14.0, 8.6)` | `7.2 × 7.2 × 0.4` |
| 🟥 Missing | 0.6 | `(10.2, 0.1, 27.1)` | `20.1 × 0.3 × 1.8` |
| 🟩 Added | 7.6 | `(10.3, 14.0, 1.7)` | `11.3 × 11.3 × 3.4` |
| 🟩 Added | 2.7 | `(10.3, 13.9, 8.5)` | `10.0 × 9.8 × 0.5` |

![z_joint_lower 4-view 3D diff](images/z_joint_lower.webp)

</details>

<a id="front_skirt_a_350"></a>
<details>
<summary><strong>#31 &nbsp; <code>front_skirt_a_350</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.15%</strong> &nbsp;(🟥 19.2 mm³ missing · 🟩 42.9 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/skirt_front.sc`](../parts_printed/skirt_front.sc) (config `A_350`) · **Ref Vol:** `42,451.8 mm³` · **Rebuild Vol:** `42,439.1 mm³` · **Noise:** `192.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 7.9 | `(35.9, 15.5, 51.0)` | `11.3 × 9.0 × 9.3` |
| 🟥 Missing | 3.2 | `(27.8, 10.9, 10.8)` | `1.5 × 3.8 × 6.4` |
| 🟥 Missing | 1.2 | `(100.5, 7.2, 66.3)` | `69.0 × 0.4 × 0.5` |
| 🟥 Missing | 1.2 | `(100.5, 12.8, 66.3)` | `69.0 × 0.4 × 0.5` |
| 🟥 Missing | 1.1 | `(41.8, 12.7, 31.0)` | `2.6 × 0.7 × 6.5` |
| 🟩 Added | 29.1 | `(21.4, 5.1, 30.4)` | `42.8 × 10.3 × 52.2` |
| 🟩 Added | 13.8 | `(37.0, 6.2, 58.5)` | `18.9 × 12.3 × 6.3` |

![front_skirt_a_350 4-view 3D diff](images/front_skirt_a_350.webp)

</details>

<a id="front_skirt_b_350"></a>
<details>
<summary><strong>#32 &nbsp; <code>front_skirt_b_350</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.15%</strong> &nbsp;(🟥 19.2 mm³ missing · 🟩 42.9 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/skirt_front.sc`](../parts_printed/skirt_front.sc) (config `B_350`) · **Ref Vol:** `42,451.4 mm³` · **Rebuild Vol:** `42,439.1 mm³` · **Noise:** `191.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 7.9 | `(114.6, 15.5, 51.0)` | `11.3 × 9.0 × 9.3` |
| 🟥 Missing | 3.2 | `(122.7, 11.0, 10.8)` | `1.5 × 3.8 × 6.4` |
| 🟥 Missing | 1.2 | `(50.0, 7.2, 66.3)` | `69.0 × 0.4 × 0.5` |
| 🟥 Missing | 1.2 | `(50.0, 12.8, 66.3)` | `69.0 × 0.4 × 0.5` |
| 🟥 Missing | 1.1 | `(108.7, 12.7, 31.0)` | `2.6 × 0.7 × 6.5` |
| 🟩 Added | 29.1 | `(129.1, 5.1, 30.4)` | `42.8 × 10.3 × 52.2` |
| 🟩 Added | 13.8 | `(113.5, 6.2, 58.5)` | `18.9 × 12.3 × 6.3` |

![front_skirt_b_350 4-view 3D diff](images/front_skirt_b_350.webp)

</details>

<a id="keystone_panel"></a>
<details>
<summary><strong>#33 &nbsp; <code>keystone_panel</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.14%</strong> &nbsp;(🟥 61.9 mm³ missing · 🟩 1.8 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/keystone_panel.sc`](../parts_printed/keystone_panel.sc) · **Ref Vol:** `45,650.7 mm³` · **Rebuild Vol:** `45,589.7 mm³` · **Noise:** `22.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 10.2 | `(5.0, 5.5, 30.3)` | `4.0 × 3.0 × 3.0` |
| 🟥 Missing | 10.1 | `(59.8, 5.5, 47.5)` | `2.1 × 3.0 × 4.8` |
| 🟥 Missing | 6.5 | `(3.7, 11.8, 60.3)` | `1.5 × 9.6 × 1.4` |
| 🟥 Missing | 5.6 | `(0.7, 10.9, 2.8)` | `1.5 × 7.9 × 5.4` |
| 🟥 Missing | 5.6 | `(117.3, 10.9, 2.8)` | `1.5 × 7.9 × 5.4` |
| 🟩 Added | 1.8 | `(91.3, 11.0, 12.0)` | `0.7 × 2.5 × 10.7` |

![keystone_panel 4-view 3D diff](images/keystone_panel.webp)

</details>

<a id="z_joint_upper"></a>
<details>
<summary><strong>#34 &nbsp; <code>z_joint_upper</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.11%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 8.3 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_joint_upper.sc`](../parts_printed/z_joint_upper.sc) · **Ref Vol:** `7,374.6 mm³` · **Rebuild Vol:** `7,378.9 mm³` · **Noise:** `14.7 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 4.2 | `(18.9, 1.7, 4.0)` | `2.3 × 2.9 × 8.0` |
| 🟩 Added | 4.2 | `(1.1, 1.7, 4.0)` | `2.3 × 3.0 × 8.0` |

![z_joint_upper 4-view 3D diff](images/z_joint_upper.webp)

</details>

<a id="fan_grill_a"></a>
<details>
<summary><strong>#35 &nbsp; <code>fan_grill_a</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.11%</strong> &nbsp;(🟥 5.7 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/fan_grill.sc`](../parts_printed/fan_grill.sc) · **Ref Vol:** `5,310.6 mm³` · **Rebuild Vol:** `5,306.5 mm³` · **Noise:** `6.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 1.0 | `(2.7, 49.0, 1.1)` | `1.0 × 2.2 × 2.2` |
| 🟥 Missing | 1.0 | `(2.7, 58.9, 11.0)` | `1.0 × 2.2 × 2.2` |
| 🟥 Missing | 1.0 | `(2.7, 11.0, 1.1)` | `1.0 × 2.2 × 2.2` |
| 🟥 Missing | 1.0 | `(2.7, 11.0, 58.9)` | `1.0 × 2.2 × 2.2` |
| 🟥 Missing | 1.0 | `(2.7, 1.1, 11.0)` | `1.0 × 2.2 × 2.2` |

![fan_grill_a 4-view 3D diff](images/fan_grill_a.webp)

</details>

<a id="xy_joint_right_upper"></a>
<details>
<summary><strong>#36 &nbsp; <code>xy_joint_right_upper</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.10%</strong> &nbsp;(🟥 6.5 mm³ missing · 🟩 6.6 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/xy_joint_right_upper.sc`](../parts_printed/xy_joint_right_upper.sc) · **Ref Vol:** `12,711.9 mm³` · **Rebuild Vol:** `12,712.3 mm³` · **Noise:** `4.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 6.5 | `(35.3, 45.8, 5.0)` | `1.8 × 0.6 × 10.0` |
| 🟩 Added | 2.1 | `(2.7, 29.8, 13.6)` | `5.1 × 3.9 × 4.7` |
| 🟩 Added | 2.0 | `(2.7, 46.0, 13.6)` | `5.1 × 4.0 × 4.7` |
| 🟩 Added | 1.1 | `(18.0, 18.5, 10.5)` | `1.2 × 3.9 × 1.1` |
| 🟩 Added | 0.8 | `(49.5, 29.3, 10.5)` | `0.6 × 3.0 × 1.1` |
| 🟩 Added | 0.5 | `(32.3, 46.6, 13.0)` | `0.4 × 2.3 × 6.0` |

![xy_joint_right_upper 4-view 3D diff](images/xy_joint_right_upper.webp)

</details>

<a id="z_motor_mount"></a>
<details>
<summary><strong>#37 &nbsp; <code>z_motor_mount</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.10%</strong> &nbsp;(🟥 9.2 mm³ missing · 🟩 4.9 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_motor_mount.sc`](../parts_printed/z_motor_mount.sc) · **Ref Vol:** `13,905.6 mm³` · **Rebuild Vol:** `13,902.8 mm³` · **Noise:** `6.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 6.2 | `(41.7, 12.7, 23.0)` | `0.7 × 21.3 × 39.4` |
| 🟥 Missing | 2.0 | `(30.9, 3.5, 49.8)` | `22.1 × 7.0 × 0.4` |
| 🟥 Missing | 1.1 | `(2.2, 23.5, 40.9)` | `4.5 × 1.7 × 3.6` |
| 🟩 Added | 1.9 | `(40.7, 0.9, 45.9)` | `1.7 × 1.4 × 7.6` |
| 🟩 Added | 1.7 | `(40.1, 26.7, 1.6)` | `3.5 × 7.9 × 3.2` |
| 🟩 Added | 0.8 | `(36.5, 22.9, 5.5)` | `6.6 × 0.3 × 6.6` |
| 🟩 Added | 0.5 | `(36.5, 22.3, 36.0)` | `6.6 × 1.4 × 5.6` |

![z_motor_mount 4-view 3D diff](images/z_motor_mount.webp)

</details>

<a id="panel_door_handle_a"></a>
<details>
<summary><strong>#38 &nbsp; <code>panel_door_handle_a</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.10%</strong> &nbsp;(🟥 3.4 mm³ missing · 🟩 0.9 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_door_handle.sc`](../parts_printed/panel_door_handle.sc) (config `A`) · **Ref Vol:** `4,279.9 mm³` · **Rebuild Vol:** `4,277.0 mm³` · **Noise:** `0.6 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 3.4 | `(23.5, 4.5, 22.9)` | `1.8 × 1.8 × 6.3` |
| 🟩 Added | 0.9 | `(1.2, 0.7, 25.8)` | `2.4 × 1.4 × 2.4` |

![panel_door_handle_a 4-view 3D diff](images/panel_door_handle_a.webp)

</details>

<a id="panel_door_handle_b"></a>
<details>
<summary><strong>#39 &nbsp; <code>panel_door_handle_b</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.10%</strong> &nbsp;(🟥 3.4 mm³ missing · 🟩 0.9 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_door_handle.sc`](../parts_printed/panel_door_handle.sc) (config `B`) · **Ref Vol:** `4,279.9 mm³` · **Rebuild Vol:** `4,277.0 mm³` · **Noise:** `0.6 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 3.4 | `(23.5, 4.5, 4.1)` | `1.8 × 1.8 × 6.2` |
| 🟩 Added | 0.9 | `(1.2, 0.7, 1.2)` | `2.4 × 1.4 × 2.4` |

![panel_door_handle_b 4-view 3D diff](images/panel_door_handle_b.webp)

</details>

<a id="xy_joint_left_upper"></a>
<details>
<summary><strong>#40 &nbsp; <code>xy_joint_left_upper</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.10%</strong> &nbsp;(🟥 1.5 mm³ missing · 🟩 11.6 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/xy_joint_left_upper.sc`](../parts_printed/xy_joint_left_upper.sc) · **Ref Vol:** `13,224.1 mm³` · **Rebuild Vol:** `13,233.4 mm³` · **Noise:** `5.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 0.9 | `(11.7, 10.5, 9.7)` | `3.5 × 4.1 × 0.7` |
| 🟥 Missing | 0.6 | `(29.0, 11.2, 9.7)` | `2.9 × 2.7 × 0.7` |
| 🟩 Added | 5.1 | `(5.5, 19.0, 10.3)` | `11.0 × 23.6 × 0.7` |
| 🟩 Added | 2.4 | `(32.3, 14.6, 10.0)` | `3.7 × 11.8 × 1.3` |
| 🟩 Added | 2.1 | `(48.8, 29.8, 13.6)` | `5.1 × 4.0 × 4.7` |
| 🟩 Added | 2.0 | `(48.8, 46.0, 13.6)` | `5.1 × 4.0 × 4.7` |

![xy_joint_left_upper 4-view 3D diff](images/xy_joint_left_upper.webp)

</details>

<a id="xy_joint_right_lower"></a>
<details>
<summary><strong>#41 &nbsp; <code>xy_joint_right_lower</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.09%</strong> &nbsp;(🟥 20.7 mm³ missing · 🟩 20.3 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/xy_joint_right_lower.sc`](../parts_printed/xy_joint_right_lower.sc) · **Ref Vol:** `43,946.4 mm³` · **Rebuild Vol:** `43,948.1 mm³` · **Noise:** `14.9 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 9.2 | `(16.8, 29.9, 24.2)` | `32.1 × 24.3 × 1.0` |
| 🟥 Missing | 5.6 | `(14.4, 7.0, 24.2)` | `20.7 × 11.0 × 0.9` |
| 🟥 Missing | 4.6 | `(12.9, 8.4, 6.5)` | `4.9 × 4.9 × 7.1` |
| 🟥 Missing | 1.3 | `(23.3, 43.9, 0.2)` | `11.6 × 4.4 × 0.4` |
| 🟩 Added | 8.2 | `(7.9, 30.1, 12.0)` | `15.4 × 35.8 × 24.0` |
| 🟩 Added | 3.4 | `(12.9, 8.4, 6.7)` | `5.3 × 5.3 × 7.3` |
| 🟩 Added | 2.1 | `(18.2, 1.2, 15.2)` | `6.8 × 1.8 × 4.9` |
| 🟩 Added | 1.9 | `(8.5, 22.6, 0.2)` | `9.2 × 10.5 × 0.4` |
| 🟩 Added | 1.9 | `(23.9, 35.5, 0.2)` | `9.2 × 10.5 × 0.4` |

![xy_joint_right_lower 4-view 3D diff](images/xy_joint_right_lower.webp)

</details>

<a id="panel_door_hinge_door"></a>
<details>
<summary><strong>#42 &nbsp; <code>panel_door_hinge_door</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.09%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 2.5 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_door_hinge_door.sc`](../parts_printed/panel_door_hinge_door.sc) · **Ref Vol:** `2,733.6 mm³` · **Rebuild Vol:** `2,737.1 mm³` · **Noise:** `2.2 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 1.3 | `(11.7, 6.3, 3.4)` | `1.5 × 0.7 × 6.6` |
| 🟩 Added | 1.3 | `(11.7, 6.3, 36.6)` | `1.5 × 0.7 × 6.6` |

![panel_door_hinge_door 4-view 3D diff](images/panel_door_hinge_door.webp)

</details>

<a id="side_fan_support"></a>
<details>
<summary><strong>#43 &nbsp; <code>side_fan_support</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.09%</strong> &nbsp;(🟥 26.5 mm³ missing · 🟩 4.0 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/side_fan_support.sc`](../parts_printed/side_fan_support.sc) · **Ref Vol:** `34,395.8 mm³` · **Rebuild Vol:** `34,392.4 mm³` · **Noise:** `67.0 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 7.3 | `(0.5, 0.9, 14.6)` | `1.0 × 1.9 × 7.4` |
| 🟥 Missing | 7.3 | `(0.5, 179.1, 14.6)` | `1.0 × 1.9 × 7.4` |
| 🟥 Missing | 3.2 | `(9.3, 114.2, 14.5)` | `10.0 × 4.9 × 4.3` |
| 🟥 Missing | 3.2 | `(9.3, 65.9, 14.5)` | `10.0 × 4.9 × 4.3` |
| 🟥 Missing | 1.9 | `(5.0, 90.0, 13.0)` | `1.5 × 6.6 × 1.5` |
| 🟩 Added | 1.0 | `(10.0, 112.7, 71.7)` | `5.9 × 0.7 × 0.7` |
| 🟩 Added | 1.0 | `(10.0, 86.7, 71.7)` | `5.9 × 0.7 × 0.7` |
| 🟩 Added | 1.0 | `(10.0, 67.3, 71.7)` | `5.9 × 0.7 × 0.7` |
| 🟩 Added | 1.0 | `(10.0, 93.3, 71.7)` | `5.9 × 0.7 × 0.7` |

![side_fan_support 4-view 3D diff](images/side_fan_support.webp)

</details>

<a id="mini12864_case_front"></a>
<details>
<summary><strong>#44 &nbsp; <code>mini12864_case_front</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.09%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 32.2 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/mini12864_case_front.sc`](../parts_printed/mini12864_case_front.sc) · **Ref Vol:** `36,903.0 mm³` · **Rebuild Vol:** `36,943.4 mm³` · **Noise:** `26.4 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 21.9 | `(59.5, 18.5, 32.2)` | `88.8 × 1.0 × 42.4` |
| 🟩 Added | 3.5 | `(58.5, 4.2, 62.3)` | `34.6 × 8.4 × 2.7` |
| 🟩 Added | 2.2 | `(58.5, 12.6, 34.0)` | `109.7 × 1.2 × 42.3` |
| 🟩 Added | 1.2 | `(11.9, 18.8, 53.2)` | `5.5 × 0.4 × 5.5` |
| 🟩 Added | 1.2 | `(105.1, 18.8, 53.2)` | `5.5 × 0.4 × 5.5` |

![mini12864_case_front 4-view 3D diff](images/mini12864_case_front.webp)

</details>

<a id="mini12864_case_hinge"></a>
<details>
<summary><strong>#45 &nbsp; <code>mini12864_case_hinge</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.07%</strong> &nbsp;(🟥 4.3 mm³ missing · 🟩 1.4 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/mini12864_case_hinge.sc`](../parts_printed/mini12864_case_hinge.sc) · **Ref Vol:** `8,483.5 mm³` · **Rebuild Vol:** `8,480.0 mm³` · **Noise:** `3.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 2.2 | `(0.2, 24.3, 9.2)` | `0.4 × 6.2 × 17.2` |
| 🟥 Missing | 2.2 | `(32.6, 24.3, 9.2)` | `0.4 × 6.2 × 17.2` |
| 🟩 Added | 1.4 | `(16.4, 25.1, 14.9)` | `32.2 × 0.3 × 0.5` |

![mini12864_case_hinge 4-view 3D diff](images/mini12864_case_hinge.webp)

</details>

<a id="z_drive_baseplate"></a>
<details>
<summary><strong>#46 &nbsp; <code>z_drive_baseplate</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.06%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 7.1 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_drive_baseplate.sc`](../parts_printed/z_drive_baseplate.sc) · **Ref Vol:** `12,275.7 mm³` · **Rebuild Vol:** `12,287.6 mm³` · **Noise:** `5.4 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 7.1 | `(24.7, 29.5, 3.2)` | `36.1 × 28.5 × 0.9` |

![z_drive_baseplate 4-view 3D diff](images/z_drive_baseplate.webp)

</details>

<a id="raspberrypi_bracket"></a>
<details>
<summary><strong>#47 &nbsp; <code>raspberrypi_bracket</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.05%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 2.2 mm³ added) &nbsp;·&nbsp; Electronics</summary>

**Source:** [`parts_printed/raspberrypi_bracket.sc`](../parts_printed/raspberrypi_bracket.sc) · **Ref Vol:** `4,765.9 mm³` · **Rebuild Vol:** `4,765.7 mm³` · **Noise:** `3.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 1.6 | `(22.5, 32.1, 3.2)` | `3.0 × 2.4 × 0.4` |
| 🟩 Added | 0.6 | `(22.9, 30.1, 3.2)` | `2.2 × 0.7 × 0.4` |

![raspberrypi_bracket 4-view 3D diff](images/raspberrypi_bracket.webp)

</details>

<a id="rear_center_skirt_350"></a>
<details>
<summary><strong>#48 &nbsp; <code>rear_center_skirt_350</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.04%</strong> &nbsp;(🟥 34.6 mm³ missing · 🟩 2.8 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/skirt_rear_center.sc`](../parts_printed/skirt_rear_center.sc) (config `350`) · **Ref Vol:** `87,118.2 mm³` · **Rebuild Vol:** `87,059.7 mm³` · **Noise:** `130.5 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 5.6 | `(0.7, 10.9, 2.8)` | `1.5 × 7.9 × 5.4` |
| 🟥 Missing | 5.6 | `(181.3, 10.9, 2.8)` | `1.5 × 7.9 × 5.4` |
| 🟥 Missing | 5.4 | `(91.0, 12.8, 66.2)` | `83.0 × 0.4 × 0.4` |
| 🟥 Missing | 5.4 | `(91.0, 7.2, 66.2)` | `83.0 × 0.4 × 0.4` |
| 🟥 Missing | 3.7 | `(4.4, 12.1, 5.5)` | `1.2 × 9.0 × 0.9` |
| 🟩 Added | 1.4 | `(3.6, 10.4, 7.0)` | `0.3 × 5.5 × 1.9` |
| 🟩 Added | 1.4 | `(178.4, 10.4, 7.0)` | `0.3 × 5.5 × 1.9` |

![rear_center_skirt_350 4-view 3D diff](images/rear_center_skirt_350.webp)

</details>

<a id="z_endstop"></a>
<details>
<summary><strong>#49 &nbsp; <code>z_endstop</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.02%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 1.7 mm³ added) &nbsp;·&nbsp; Print Bed</summary>

**Source:** [`parts_printed/z_endstop.sc`](../parts_printed/z_endstop.sc) · **Ref Vol:** `7,132.4 mm³` · **Rebuild Vol:** `7,134.3 mm³` · **Noise:** `0.8 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 0.8 | `(10.8, 18.8, 8.9)` | `8.9 × 2.4 × 0.3` |
| 🟩 Added | 0.8 | `(10.8, 10.2, 8.9)` | `8.9 × 2.4 × 0.3` |

![z_endstop 4-view 3D diff](images/z_endstop.webp)

</details>

<a id="filter_access_cover"></a>
<details>
<summary><strong>#50 &nbsp; <code>filter_access_cover</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.01%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 2.7 mm³ added) &nbsp;·&nbsp; Exhaust Filter</summary>

**Source:** [`parts_printed/filter_access_cover.sc`](../parts_printed/filter_access_cover.sc) · **Ref Vol:** `24,492.8 mm³` · **Rebuild Vol:** `24,495.7 mm³` · **Noise:** `16.1 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟩 Added | 1.4 | `(132.6, 6.0, 1.7)` | `2.6 × 2.4 × 3.0` |
| 🟩 Added | 1.4 | `(2.2, 6.0, 1.7)` | `2.6 × 2.4 × 2.9` |

![filter_access_cover 4-view 3D diff](images/filter_access_cover.webp)

</details>

<a id="z_drive_retainer"></a>
<details>
<summary><strong>#51 &nbsp; <code>z_drive_retainer</code></strong> &nbsp;—&nbsp; 🟢 < 0.25% &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.5 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_drive_retainer.sc`](../parts_printed/z_drive_retainer.sc) · **Ref Vol:** `19,998.8 mm³` · **Rebuild Vol:** `19,999.4 mm³` · **Noise:** `3.2 mm³`

| Type | Volume (mm³) | Center `(X, Y, Z)` mm | Size `(dX × dY × dZ)` mm |
| :--- | ---: | :--- | :--- |
| 🟥 Missing | 0.5 | `(10.4, 38.1, 0.4)` | `2.0 × 2.5 × 0.7` |

![z_drive_retainer 4-view 3D diff](images/z_drive_retainer.webp)

</details>

<a id="belt_tensioner"></a>
<details>
<summary><strong>#52 &nbsp; <code>belt_tensioner</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/belt_tensioner.sc`](../parts_printed/belt_tensioner.sc) · **Ref Vol:** `1,781.3 mm³` · **Rebuild Vol:** `1,780.1 mm³` · **Noise:** `1.3 mm³`

![belt_tensioner 4-view 3D diff](images/belt_tensioner.webp)

</details>

<a id="bowden_retainer"></a>
<details>
<summary><strong>#53 &nbsp; <code>bowden_retainer</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Spool Holder</summary>

**Source:** [`parts_printed/bowden_retainer.sc`](../parts_printed/bowden_retainer.sc) · **Ref Vol:** `5,510.5 mm³` · **Rebuild Vol:** `5,510.5 mm³` · **Noise:** `0.1 mm³`

![bowden_retainer 4-view 3D diff](images/bowden_retainer.webp)

</details>

<a id="btt_knob_light_shield"></a>
<details>
<summary><strong>#54 &nbsp; <code>btt_knob_light_shield</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/btt_knob_light_shield.sc`](../parts_printed/btt_knob_light_shield.sc) · **Ref Vol:** `1,028.9 mm³` · **Rebuild Vol:** `1,030.8 mm³` · **Noise:** `2.6 mm³`

![btt_knob_light_shield 4-view 3D diff](images/btt_knob_light_shield.webp)

</details>

<a id="exhaust_fan_grill"></a>
<details>
<summary><strong>#55 &nbsp; <code>exhaust_fan_grill</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Exhaust Filter</summary>

**Source:** [`parts_printed/exhaust_fan_grill.sc`](../parts_printed/exhaust_fan_grill.sc) · **Ref Vol:** `5,551.2 mm³` · **Rebuild Vol:** `5,553.2 mm³` · **Noise:** `5.7 mm³`

![exhaust_fan_grill 4-view 3D diff](images/exhaust_fan_grill.webp)

</details>

<a id="exhaust_filter_grill"></a>
<details>
<summary><strong>#56 &nbsp; <code>exhaust_filter_grill</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Exhaust Filter</summary>

**Source:** [`parts_printed/exhaust_filter_grill.sc`](../parts_printed/exhaust_filter_grill.sc) · **Ref Vol:** `8,933.7 mm³` · **Rebuild Vol:** `8,933.7 mm³` · **Noise:** `0.0 mm³`

![exhaust_filter_grill 4-view 3D diff](images/exhaust_filter_grill.webp)

</details>

<a id="exhaust_filter_mount"></a>
<details>
<summary><strong>#57 &nbsp; <code>exhaust_filter_mount</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Exhaust Filter</summary>

**Source:** [`parts_printed/exhaust_filter_mount.sc`](../parts_printed/exhaust_filter_mount.sc) · **Ref Vol:** `2,112.4 mm³` · **Rebuild Vol:** `2,112.4 mm³` · **Noise:** `0.0 mm³`

![exhaust_filter_mount 4-view 3D diff](images/exhaust_filter_mount.webp)

</details>

<a id="fan_grill_retainer"></a>
<details>
<summary><strong>#58 &nbsp; <code>fan_grill_retainer</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Skirts</summary>

**Source:** [`parts_printed/fan_grill_retainer.sc`](../parts_printed/fan_grill_retainer.sc) · **Ref Vol:** `3,831.6 mm³` · **Rebuild Vol:** `3,833.2 mm³` · **Noise:** `2.5 mm³`

![fan_grill_retainer 4-view 3D diff](images/fan_grill_retainer.webp)

</details>

<a id="panel_bottom_clip"></a>
<details>
<summary><strong>#59 &nbsp; <code>panel_bottom_clip</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_bottom_clip.sc`](../parts_printed/panel_bottom_clip.sc) · **Ref Vol:** `3,144.0 mm³` · **Rebuild Vol:** `3,143.7 mm³` · **Noise:** `0.5 mm³`

![panel_bottom_clip 4-view 3D diff](images/panel_bottom_clip.webp)

</details>

<a id="panel_bottom_hinge"></a>
<details>
<summary><strong>#60 &nbsp; <code>panel_bottom_hinge</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_bottom_hinge.sc`](../parts_printed/panel_bottom_hinge.sc) · **Ref Vol:** `1,406.1 mm³` · **Rebuild Vol:** `1,406.2 mm³` · **Noise:** `0.2 mm³`

![panel_bottom_hinge 4-view 3D diff](images/panel_bottom_hinge.webp)

</details>

<a id="panel_corner_clip_4mm"></a>
<details>
<summary><strong>#61 &nbsp; <code>panel_corner_clip_4mm</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_corner_clip_4mm.sc`](../parts_printed/panel_corner_clip_4mm.sc) · **Ref Vol:** `2,744.6 mm³` · **Rebuild Vol:** `2,743.6 mm³` · **Noise:** `8.5 mm³`

![panel_corner_clip_4mm 4-view 3D diff](images/panel_corner_clip_4mm.webp)

</details>

<a id="panel_corner_clip_6mm"></a>
<details>
<summary><strong>#62 &nbsp; <code>panel_corner_clip_6mm</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_corner_clip_6mm.sc`](../parts_printed/panel_corner_clip_6mm.sc) · **Ref Vol:** `4,082.4 mm³` · **Rebuild Vol:** `4,081.5 mm³` · **Noise:** `7.4 mm³`

![panel_corner_clip_6mm 4-view 3D diff](images/panel_corner_clip_6mm.webp)

</details>

<a id="panel_door_hinge_frame"></a>
<details>
<summary><strong>#63 &nbsp; <code>panel_door_hinge_frame</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_door_hinge_frame.sc`](../parts_printed/panel_door_hinge_frame.sc) · **Ref Vol:** `2,247.0 mm³` · **Rebuild Vol:** `2,247.0 mm³` · **Noise:** `0.1 mm³`

![panel_door_hinge_frame 4-view 3D diff](images/panel_door_hinge_frame.webp)

</details>

<a id="panel_door_latch"></a>
<details>
<summary><strong>#64 &nbsp; <code>panel_door_latch</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_door_latch.sc`](../parts_printed/panel_door_latch.sc) · **Ref Vol:** `3,654.3 mm³` · **Rebuild Vol:** `3,654.9 mm³` · **Noise:** `0.8 mm³`

![panel_door_latch 4-view 3D diff](images/panel_door_latch.webp)

</details>

<a id="panel_midspan_clip_4mm"></a>
<details>
<summary><strong>#65 &nbsp; <code>panel_midspan_clip_4mm</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_midspan_clip_4mm.sc`](../parts_printed/panel_midspan_clip_4mm.sc) · **Ref Vol:** `1,803.1 mm³` · **Rebuild Vol:** `1,802.9 mm³` · **Noise:** `1.2 mm³`

![panel_midspan_clip_4mm 4-view 3D diff](images/panel_midspan_clip_4mm.webp)

</details>

<a id="panel_midspan_clip_6mm"></a>
<details>
<summary><strong>#66 &nbsp; <code>panel_midspan_clip_6mm</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/panel_midspan_clip_6mm.sc`](../parts_printed/panel_midspan_clip_6mm.sc) · **Ref Vol:** `2,653.4 mm³` · **Rebuild Vol:** `2,653.3 mm³` · **Noise:** `1.3 mm³`

![panel_midspan_clip_6mm 4-view 3D diff](images/panel_midspan_clip_6mm.webp)

</details>

<a id="ssr_mount_bracket"></a>
<details>
<summary><strong>#67 &nbsp; <code>ssr_mount_bracket</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Electronics</summary>

**Source:** [`parts_printed/ssr_mount_bracket.sc`](../parts_printed/ssr_mount_bracket.sc) · **Ref Vol:** `7,023.4 mm³` · **Rebuild Vol:** `7,024.4 mm³` · **Noise:** `2.6 mm³`

![ssr_mount_bracket 4-view 3D diff](images/ssr_mount_bracket.webp)

</details>

<a id="z_belt_clip_lower"></a>
<details>
<summary><strong>#68 &nbsp; <code>z_belt_clip_lower</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_belt_clip_lower.sc`](../parts_printed/z_belt_clip_lower.sc) · **Ref Vol:** `2,440.2 mm³` · **Rebuild Vol:** `2,440.2 mm³` · **Noise:** `0.6 mm³`

![z_belt_clip_lower 4-view 3D diff](images/z_belt_clip_lower.webp)

</details>

<a id="z_belt_clip_upper"></a>
<details>
<summary><strong>#69 &nbsp; <code>z_belt_clip_upper</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_belt_clip_upper.sc`](../parts_printed/z_belt_clip_upper.sc) · **Ref Vol:** `2,443.1 mm³` · **Rebuild Vol:** `2,443.1 mm³` · **Noise:** `0.0 mm³`

![z_belt_clip_upper 4-view 3D diff](images/z_belt_clip_upper.webp)

</details>

<a id="z_belt_cover_a"></a>
<details>
<summary><strong>#70 &nbsp; <code>z_belt_cover_a</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/z_belt_cover.sc`](../parts_printed/z_belt_cover.sc) (config `A`) · **Ref Vol:** `6,276.4 mm³` · **Rebuild Vol:** `6,295.1 mm³` · **Noise:** `19.0 mm³`

![z_belt_cover_a 4-view 3D diff](images/z_belt_cover_a.webp)

</details>

<a id="z_belt_cover_b"></a>
<details>
<summary><strong>#71 &nbsp; <code>z_belt_cover_b</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Panels</summary>

**Source:** [`parts_printed/z_belt_cover.sc`](../parts_printed/z_belt_cover.sc) (config `B`) · **Ref Vol:** `6,276.4 mm³` · **Rebuild Vol:** `6,295.1 mm³` · **Noise:** `19.0 mm³`

![z_belt_cover_b 4-view 3D diff](images/z_belt_cover_b.webp)

</details>

<a id="z_chain_guide"></a>
<details>
<summary><strong>#72 &nbsp; <code>z_chain_guide</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/z_chain_guide.sc`](../parts_printed/z_chain_guide.sc) · **Ref Vol:** `6,383.3 mm³` · **Rebuild Vol:** `6,389.8 mm³` · **Noise:** `12.9 mm³`

![z_chain_guide 4-view 3D diff](images/z_chain_guide.webp)

</details>

<a id="z_chain_retainer_bracket"></a>
<details>
<summary><strong>#73 &nbsp; <code>z_chain_retainer_bracket</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Gantry</summary>

**Source:** [`parts_printed/z_chain_retainer_bracket.sc`](../parts_printed/z_chain_retainer_bracket.sc) · **Ref Vol:** `526.2 mm³` · **Rebuild Vol:** `526.2 mm³` · **Noise:** `0.1 mm³`

![z_chain_retainer_bracket 4-view 3D diff](images/z_chain_retainer_bracket.webp)

</details>

<a id="z_drive_main"></a>
<details>
<summary><strong>#74 &nbsp; <code>z_drive_main</code></strong> &nbsp;—&nbsp; 🟢 Exact &nbsp;|&nbsp; <strong>0.00%</strong> &nbsp;(🟥 0.0 mm³ missing · 🟩 0.0 mm³ added) &nbsp;·&nbsp; Z-Assembly</summary>

**Source:** [`parts_printed/z_drive_main.sc`](../parts_printed/z_drive_main.sc) · **Ref Vol:** `49,016.1 mm³` · **Rebuild Vol:** `49,014.0 mm³` · **Noise:** `4.5 mm³`

![z_drive_main 4-view 3D diff](images/z_drive_main.webp)

</details>
