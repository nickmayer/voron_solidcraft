{
  "format": "solidcraft/81",
  "format_pending": [
    "obj-fan-diagonals"
  ],
  "name": "Untitled",
  "units": "mm",
  "params": [],
  "features": [
    {
      "id": 1,
      "name": "PcbSketch",
      "suppressed": false,
      "param_names": [
        "d1"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "17"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-52.5, 9.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [52.5, 9.0],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [52.5, 61.0],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [-52.5, 61.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          }
        ],
        "counters": {
          "k": 4,
          "l": 4,
          "p": 4
        }
      }
    },
    {
      "id": 2,
      "name": "PcbExt",
      "suppressed": false,
      "body_names": [
        "Mini12864Pcb"
      ],
      "requested_body_names": [
        "Mini12864Pcb"
      ],
      "param_names": [
        "d2"
      ],
      "type": "extrude",
      "sketch": 1,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "1.6",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 3,
      "name": "LcdSketch",
      "suppressed": false,
      "param_names": [
        "d3"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "12.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [-38.0, 14.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [18.0, 14.5],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [18.0, 51.5],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [-38.0, 51.5],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          }
        ],
        "counters": {
          "k": 4,
          "l": 4,
          "p": 4
        }
      }
    },
    {
      "id": 4,
      "name": "LcdExt",
      "suppressed": false,
      "body_names": [
        "Mini12864Lcd"
      ],
      "requested_body_names": [
        "Mini12864Lcd"
      ],
      "param_names": [
        "d4"
      ],
      "type": "extrude",
      "sketch": 3,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "4.5",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 5,
      "name": "EncHouseSketch",
      "suppressed": false,
      "param_names": [
        "d5"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "13.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "p1",
            "pos": [30.5, 26.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [42.5, 26.0],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [42.5, 38.0],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [30.5, 38.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "l1",
            "type": "line",
            "a": 1,
            "b": 2,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l2",
            "type": "line",
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l3",
            "type": "line",
            "a": 3,
            "b": 4,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l4",
            "type": "line",
            "a": 4,
            "b": 1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "horizontal",
            "l": 0
          },
          {
            "id": "k2",
            "type": "horizontal",
            "l": 2
          },
          {
            "id": "k3",
            "type": "vertical",
            "l": 1
          },
          {
            "id": "k4",
            "type": "vertical",
            "l": 3
          }
        ],
        "counters": {
          "k": 4,
          "l": 4,
          "p": 4
        }
      }
    },
    {
      "id": 6,
      "name": "EncHouseExt",
      "suppressed": false,
      "body_names": [
        "EncoderHousing"
      ],
      "requested_body_names": [
        "EncoderHousing"
      ],
      "param_names": [
        "d6"
      ],
      "type": "extrude",
      "sketch": 5,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "3.5",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 7,
      "name": "StemSketch",
      "suppressed": false,
      "param_names": [
        "d7"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "10.6"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "c1.center",
            "pos": [36.5, 32.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 5.0,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [],
        "counters": {
          "c": 1
        }
      }
    },
    {
      "id": 8,
      "name": "StemExt",
      "suppressed": false,
      "body_names": [
        "EncoderKnob"
      ],
      "requested_body_names": [
        "EncoderKnob"
      ],
      "param_names": [
        "d8"
      ],
      "type": "extrude",
      "sketch": 7,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "2.9",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 9,
      "name": "KnobHeadSketch",
      "suppressed": false,
      "param_names": [
        "d9"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "-3.5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "c1.center",
            "pos": [36.5, 32.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 15.0,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [],
        "counters": {
          "c": 1
        }
      }
    },
    {
      "id": 10,
      "name": "KnobHeadJoin",
      "suppressed": false,
      "param_names": [
        "d10"
      ],
      "type": "extrude",
      "sketch": 9,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "14.2",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "join",
      "targets": [
        "EncoderKnob"
      ]
    },
    {
      "id": 11,
      "name": "KnobFrontChamfer",
      "suppressed": false,
      "param_names": [
        "d11"
      ],
      "edge_refs": [
        {
          "dir": [0.0, 1.0, 0.0],
          "min": [21.499999999999996, -3.5000000000000004, -47.0],
          "max": [51.5, 13.500000000000002, -16.999999999999996]
        }
      ],
      "edge_names": [
        "F10:side:c1|F10:start"
      ],
      "type": "chamfer",
      "edges": [
        [51.5, -3.5, -32.0]
      ],
      "distance": "1.2",
      "body": "EncoderKnob"
    },
    {
      "id": 12,
      "name": "ResetSketch",
      "suppressed": false,
      "param_names": [
        "d12"
      ],
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XZ"
        },
        "distance": "5"
      },
      "sketch": {
        "points": [
          {
            "id": "origin",
            "pos": [0.0, 0.0],
            "fixed": true
          },
          {
            "id": "c1.center",
            "pos": [36.5, 50.5],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 1.8,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [],
        "counters": {
          "c": 1
        }
      }
    },
    {
      "id": 13,
      "name": "ResetExt",
      "suppressed": false,
      "body_names": [
        "ResetButton"
      ],
      "requested_body_names": [
        "ResetButton"
      ],
      "param_names": [
        "d13"
      ],
      "type": "extrude",
      "sketch": 12,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "12",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    }
  ],
  "next_id": 14,
  "next_component_color_index": 0,
  "materials": {
    "EncoderHousing": "Stainless Steel",
    "EncoderKnob": "ABS Plastic",
    "Mini12864Lcd": "Polycarbonate",
    "Mini12864Pcb": "ABS Plastic",
    "ResetButton": "ABS Plastic"
  },
  "appearances": {
    "bodies": {
      "EncoderHousing": {
        "name": "EncSteel",
        "color": [184, 188, 194],
        "opacity": 1.0
      },
      "EncoderKnob": {
        "name": "KnobBlack",
        "color": [32, 34, 38],
        "opacity": 1.0
      },
      "Mini12864Lcd": {
        "name": "LcdBlueGlass",
        "color": [72, 92, 138],
        "opacity": 0.92
      },
      "Mini12864Pcb": {
        "name": "PcbGreen",
        "color": [28, 88, 54],
        "opacity": 1.0
      },
      "ResetButton": {
        "name": "ResetBlack",
        "color": [32, 34, 38],
        "opacity": 1.0
      }
    }
  }
}