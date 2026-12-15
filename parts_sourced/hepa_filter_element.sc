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
      "name": "FrameSketch",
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
            "id": "p1",
            "pos": [-65.0, -32.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [65.0, -32.5],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [65.0, 32.5],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [-65.0, 32.5],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [-62.0, -29.5],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [62.0, -29.5],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [62.0, 29.5],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [-62.0, 29.5],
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
            "b": 7,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l7",
            "type": "line",
            "a": 7,
            "b": 8,
            "construction": false,
            "fixed": true
          },
          {
            "id": "l8",
            "type": "line",
            "a": 8,
            "b": 5,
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
          },
          {
            "id": "k5",
            "type": "horizontal",
            "l": 4
          },
          {
            "id": "k6",
            "type": "horizontal",
            "l": 6
          },
          {
            "id": "k7",
            "type": "vertical",
            "l": 5
          },
          {
            "id": "k8",
            "type": "vertical",
            "l": 7
          }
        ],
        "counters": {
          "k": 8,
          "l": 8,
          "p": 8
        }
      }
    },
    {
      "id": 2,
      "name": "HepaFrameExt",
      "suppressed": false,
      "body_names": [
        "HepaFrame"
      ],
      "requested_body_names": [
        "HepaFrame"
      ],
      "param_names": [
        "d2"
      ],
      "type": "extrude",
      "sketch": 1,
      "profiles": {
        "type": "curves",
        "loops": [
          [
            "l1",
            "l2",
            "l3",
            "l4"
          ]
        ],
        "sides": [
          [
            {
              "curve": "l1",
              "side": "left"
            },
            {
              "curve": "l2",
              "side": "left"
            },
            {
              "curve": "l3",
              "side": "left"
            },
            {
              "curve": "l4",
              "side": "left"
            }
          ]
        ]
      },
      "extent": {
        "distance": "7",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 3,
      "name": "CoreSketch",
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
        "distance": "-2.8"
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
            "pos": [-62.0, -29.5],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [62.0, -29.5],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [62.0, 29.5],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [-62.0, 29.5],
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
      "name": "HepaCoreExt",
      "suppressed": false,
      "body_names": [
        "HepaCore"
      ],
      "requested_body_names": [
        "HepaCore"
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
        "distance": "5.6",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    }
  ],
  "next_id": 5,
  "next_component_color_index": 0,
  "materials": {
    "HepaCore": "ABS Plastic",
    "HepaFrame": "ABS Plastic"
  },
  "appearances": {
    "bodies": {
      "HepaCore": {
        "name": "CharcoalGrey",
        "color": [60, 62, 66],
        "opacity": 1.0
      },
      "HepaFrame": {
        "name": "HepaWhite",
        "color": [236, 235, 230],
        "opacity": 1.0
      }
    }
  }
}