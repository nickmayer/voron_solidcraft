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
      "name": "ShankSketch",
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
        "distance": "-10"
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
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 4.7,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "c": 1,
          "k": 1
        }
      }
    },
    {
      "id": 2,
      "name": "ShankExt",
      "suppressed": false,
      "body_names": [
        "BspBody"
      ],
      "requested_body_names": [
        "BspBody"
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
        "distance": "10",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 3,
      "name": "HexSketch",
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
        "distance": "0"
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
            "pos": [-4.041451884327378, 6.999999999999999],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [-8.08290376865476, 9.898702228099129e-16],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [-4.041451884327383, -6.999999999999997],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [4.041451884327374, -7.000000000000002],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [8.08290376865476, -1.9797404456198258e-15],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [4.041451884327377, 7.0],
            "fixed": false
          },
          {
            "id": "c1.center",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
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
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l5",
            "type": "line",
            "a": 5,
            "b": 6,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l6",
            "type": "line",
            "a": 6,
            "b": 1,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c1",
            "type": "circle",
            "c": 7,
            "r": 6.999999999999999,
            "construction": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 8,
            "r": 8.08290376865476,
            "construction": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "equal",
            "a": 0,
            "b": 1
          },
          {
            "id": "k2",
            "type": "equal",
            "a": 1,
            "b": 2
          },
          {
            "id": "k3",
            "type": "equal",
            "a": 2,
            "b": 3
          },
          {
            "id": "k4",
            "type": "equal",
            "a": 3,
            "b": 4
          },
          {
            "id": "k5",
            "type": "equal",
            "a": 4,
            "b": 5
          },
          {
            "id": "k6",
            "type": "concentric",
            "a": 6,
            "b": 7
          },
          {
            "id": "k7",
            "type": "point_on_curve",
            "p": 1,
            "c": 7
          },
          {
            "id": "k8",
            "type": "point_on_curve",
            "p": 2,
            "c": 7
          },
          {
            "id": "k9",
            "type": "point_on_curve",
            "p": 3,
            "c": 7
          },
          {
            "id": "k10",
            "type": "point_on_curve",
            "p": 4,
            "c": 7
          },
          {
            "id": "k11",
            "type": "point_on_curve",
            "p": 5,
            "c": 7
          },
          {
            "id": "k12",
            "type": "point_on_curve",
            "p": 6,
            "c": 7
          },
          {
            "id": "k13",
            "type": "tangent",
            "a": 0,
            "b": 6
          },
          {
            "id": "k14",
            "type": "coincident",
            "p": 0,
            "q": 8
          },
          {
            "id": "k15",
            "type": "coincident",
            "p": 0,
            "q": 7
          }
        ],
        "counters": {
          "c": 2,
          "k": 15,
          "l": 6,
          "p": 6
        }
      }
    },
    {
      "id": 4,
      "name": "HexJoin",
      "suppressed": false,
      "param_names": [
        "d4"
      ],
      "type": "extrude",
      "sketch": 3,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "6",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "join",
      "targets": [
        "BspBody"
      ]
    },
    {
      "id": 5,
      "name": "SleeveSketch",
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
        "distance": "6"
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
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 5.25,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "c": 1,
          "k": 1
        }
      }
    },
    {
      "id": 6,
      "name": "SleeveJoin",
      "suppressed": false,
      "param_names": [
        "d6"
      ],
      "type": "extrude",
      "sketch": 5,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "5.5",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "join",
      "targets": [
        "BspBody"
      ]
    },
    {
      "id": 7,
      "name": "BoreSketch",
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
        "distance": "-10.2"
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
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 2.1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          }
        ],
        "counters": {
          "c": 1,
          "k": 1
        }
      }
    },
    {
      "id": 8,
      "name": "PtfeThruCut",
      "suppressed": false,
      "param_names": [
        "d8"
      ],
      "type": "extrude",
      "sketch": 7,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "22",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "cut",
      "targets": [
        "BspBody"
      ]
    },
    {
      "id": 9,
      "name": "ColletSketch",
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
        "distance": "11.5"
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
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "c2.center",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "c1",
            "type": "circle",
            "c": 1,
            "r": 4.75,
            "construction": false,
            "fixed": true
          },
          {
            "id": "c2",
            "type": "circle",
            "c": 2,
            "r": 2.1,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "coincident",
            "p": 0,
            "q": 1
          },
          {
            "id": "k2",
            "type": "coincident",
            "p": 0,
            "q": 2
          }
        ],
        "counters": {
          "c": 2,
          "k": 2
        }
      }
    },
    {
      "id": 10,
      "name": "ColletExt",
      "suppressed": false,
      "body_names": [
        "BspCollet"
      ],
      "requested_body_names": [
        "BspCollet"
      ],
      "param_names": [
        "d10"
      ],
      "type": "extrude",
      "sketch": 9,
      "profiles": {
        "type": "curves",
        "loops": [
          [
            "c1"
          ]
        ],
        "sides": [
          [
            {
              "curve": "c1",
              "side": "inside"
            }
          ]
        ]
      },
      "extent": {
        "distance": "3.5",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    }
  ],
  "next_id": 11,
  "next_component_color_index": 0,
  "materials": {
    "BspBody": "Stainless Steel",
    "BspCollet": "ABS Plastic"
  },
  "appearances": {
    "bodies": {
      "BspBody": {
        "name": "NickelBrass",
        "color": [200, 204, 208],
        "opacity": 1.0
      },
      "BspCollet": {
        "name": "ColletBlue",
        "color": [38, 102, 184],
        "opacity": 1.0
      }
    }
  }
}