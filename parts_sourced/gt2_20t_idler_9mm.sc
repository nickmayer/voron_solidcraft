{
  "format": "solidcraft/79",
  "name": "Untitled",
  "units": "mm",
  "params": [
    {
      "name": "flange_d",
      "expr": "18 mm",
      "unit": "mm",
      "comment": "Flange OD",
      "model": false
    },
    {
      "name": "flange_t",
      "expr": "1.5 mm",
      "unit": "mm",
      "comment": "Flange thickness",
      "model": false
    },
    {
      "name": "tooth_w",
      "expr": "10 mm",
      "unit": "mm",
      "comment": "Toothed belt width (9 mm belt + 1 mm)",
      "model": false
    },
    {
      "name": "bore_d",
      "expr": "5 mm",
      "unit": "mm",
      "comment": "Bore diameter for M5 bolt / 625 bearing",
      "model": false
    }
  ],
  "features": [
    {
      "id": 3,
      "name": "Sketch1",
      "suppressed": false,
      "param_names": [
        "d1"
      ],
      "component": 1,
      "type": "sketch",
      "plane": {
        "type": "offset",
        "base": {
          "type": "origin",
          "name": "XY"
        },
        "distance": "flange_t"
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
            "pos": [5.917197723675814, 0.0],
            "fixed": false
          },
          {
            "id": "p2",
            "pos": [6.089382870039972, 0.5276147035210073],
            "fixed": false
          },
          {
            "id": "p3",
            "pos": [6.089382870039972, -0.5276147035210073],
            "fixed": false
          },
          {
            "id": "p4",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p5",
            "pos": [5.95438916863769, 1.3799313902212536],
            "fixed": false
          },
          {
            "id": "p6",
            "pos": [5.627589453308732, 1.8285146556925806],
            "fixed": false
          },
          {
            "id": "p7",
            "pos": [5.628305348897509, 2.3835141939748326],
            "fixed": false
          },
          {
            "id": "p8",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p9",
            "pos": [5.236538368740343, 3.1524001849413152],
            "fixed": false
          },
          {
            "id": "p10",
            "pos": [4.787113517530488, 3.4780415568752363],
            "fixed": false
          },
          {
            "id": "p11",
            "pos": [4.616290085495716, 4.0060987082025035],
            "fixed": false
          },
          {
            "id": "p12",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p13",
            "pos": [4.0060987082025035, 4.616290085495716],
            "fixed": false
          },
          {
            "id": "p14",
            "pos": [3.4780415568752363, 4.787113517530488],
            "fixed": false
          },
          {
            "id": "p15",
            "pos": [3.1524001849413144, 5.2365383687403435],
            "fixed": false
          },
          {
            "id": "p16",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p17",
            "pos": [2.3835141939748334, 5.628305348897509],
            "fixed": false
          },
          {
            "id": "p18",
            "pos": [1.8285146556925809, 5.627589453308732],
            "fixed": false
          },
          {
            "id": "p19",
            "pos": [1.3799313902212536, 5.95438916863769],
            "fixed": false
          },
          {
            "id": "p20",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p21",
            "pos": [0.527614703521008, 6.089382870039972],
            "fixed": false
          },
          {
            "id": "p22",
            "pos": [3.6232386261107954e-16, 5.917197723675814],
            "fixed": false
          },
          {
            "id": "p23",
            "pos": [-0.5276147035210073, 6.089382870039972],
            "fixed": false
          },
          {
            "id": "p24",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p25",
            "pos": [-1.3799313902212529, 5.95438916863769],
            "fixed": false
          },
          {
            "id": "p26",
            "pos": [-1.8285146556925802, 5.627589453308733],
            "fixed": false
          },
          {
            "id": "p27",
            "pos": [-2.3835141939748326, 5.628305348897509],
            "fixed": false
          },
          {
            "id": "p28",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p29",
            "pos": [-3.152400184941314, 5.2365383687403435],
            "fixed": false
          },
          {
            "id": "p30",
            "pos": [-3.4780415568752354, 4.787113517530488],
            "fixed": false
          },
          {
            "id": "p31",
            "pos": [-4.0060987082025035, 4.616290085495716],
            "fixed": false
          },
          {
            "id": "p32",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p33",
            "pos": [-4.616290085495715, 4.0060987082025035],
            "fixed": false
          },
          {
            "id": "p34",
            "pos": [-4.7871135175304875, 3.4780415568752368],
            "fixed": false
          },
          {
            "id": "p35",
            "pos": [-5.236538368740343, 3.1524001849413152],
            "fixed": false
          },
          {
            "id": "p36",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p37",
            "pos": [-5.628305348897509, 2.383514193974834],
            "fixed": false
          },
          {
            "id": "p38",
            "pos": [-5.627589453308732, 1.8285146556925813],
            "fixed": false
          },
          {
            "id": "p39",
            "pos": [-5.95438916863769, 1.379931390221254],
            "fixed": false
          },
          {
            "id": "p40",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p41",
            "pos": [-6.089382870039972, 0.5276147035210084],
            "fixed": false
          },
          {
            "id": "p42",
            "pos": [-5.917197723675814, 7.246477252221591e-16],
            "fixed": false
          },
          {
            "id": "p43",
            "pos": [-6.089382870039972, -0.5276147035210069],
            "fixed": false
          },
          {
            "id": "p44",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p45",
            "pos": [-5.95438916863769, -1.3799313902212527],
            "fixed": false
          },
          {
            "id": "p46",
            "pos": [-5.627589453308733, -1.82851465569258],
            "fixed": false
          },
          {
            "id": "p47",
            "pos": [-5.628305348897509, -2.383514193974832],
            "fixed": false
          },
          {
            "id": "p48",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p49",
            "pos": [-5.2365383687403435, -3.152400184941314],
            "fixed": false
          },
          {
            "id": "p50",
            "pos": [-4.787113517530488, -3.4780415568752354],
            "fixed": false
          },
          {
            "id": "p51",
            "pos": [-4.616290085495716, -4.0060987082025035],
            "fixed": false
          },
          {
            "id": "p52",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p53",
            "pos": [-4.006098708202504, -4.616290085495715],
            "fixed": false
          },
          {
            "id": "p54",
            "pos": [-3.4780415568752368, -4.7871135175304875],
            "fixed": false
          },
          {
            "id": "p55",
            "pos": [-3.152400184941318, -5.236538368740342],
            "fixed": false
          },
          {
            "id": "p56",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p57",
            "pos": [-2.3835141939748317, -5.628305348897509],
            "fixed": false
          },
          {
            "id": "p58",
            "pos": [-1.8285146556925815, -5.627589453308732],
            "fixed": false
          },
          {
            "id": "p59",
            "pos": [-1.379931390221257, -5.9543891686376895],
            "fixed": false
          },
          {
            "id": "p60",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p61",
            "pos": [-0.5276147035210061, -6.089382870039972],
            "fixed": false
          },
          {
            "id": "p62",
            "pos": [-1.0869715878332384e-15, -5.917197723675814],
            "fixed": false
          },
          {
            "id": "p63",
            "pos": [0.5276147035210039, -6.089382870039972],
            "fixed": false
          },
          {
            "id": "p64",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p65",
            "pos": [1.3799313902212549, -5.9543891686376895],
            "fixed": false
          },
          {
            "id": "p66",
            "pos": [1.8285146556925795, -5.627589453308733],
            "fixed": false
          },
          {
            "id": "p67",
            "pos": [2.3835141939748294, -5.62830534889751],
            "fixed": false
          },
          {
            "id": "p68",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p69",
            "pos": [3.1524001849413157, -5.236538368740343],
            "fixed": false
          },
          {
            "id": "p70",
            "pos": [3.478041556875235, -4.787113517530488],
            "fixed": false
          },
          {
            "id": "p71",
            "pos": [4.006098708202501, -4.616290085495718],
            "fixed": false
          },
          {
            "id": "p72",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p73",
            "pos": [4.616290085495716, -4.006098708202503],
            "fixed": false
          },
          {
            "id": "p74",
            "pos": [4.7871135175304875, -3.4780415568752376],
            "fixed": false
          },
          {
            "id": "p75",
            "pos": [5.236538368740342, -3.152400184941318],
            "fixed": false
          },
          {
            "id": "p76",
            "pos": [0.0, 0.0],
            "fixed": false
          },
          {
            "id": "p77",
            "pos": [5.628305348897509, -2.383514193974832],
            "fixed": false
          },
          {
            "id": "p78",
            "pos": [5.627589453308732, -1.8285146556925822],
            "fixed": false
          },
          {
            "id": "p79",
            "pos": [5.9543891686376895, -1.3799313902212573],
            "fixed": false
          },
          {
            "id": "p80",
            "pos": [0.0, 0.0],
            "fixed": false
          }
        ],
        "curves": [
          {
            "id": "a1",
            "type": "arc",
            "c": 1,
            "a": 2,
            "b": 3,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a2",
            "type": "arc",
            "c": 4,
            "a": 2,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a3",
            "type": "arc",
            "c": 6,
            "a": 7,
            "b": 5,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a4",
            "type": "arc",
            "c": 8,
            "a": 7,
            "b": 9,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a5",
            "type": "arc",
            "c": 10,
            "a": 11,
            "b": 9,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a6",
            "type": "arc",
            "c": 12,
            "a": 11,
            "b": 13,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a7",
            "type": "arc",
            "c": 14,
            "a": 15,
            "b": 13,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a8",
            "type": "arc",
            "c": 16,
            "a": 15,
            "b": 17,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a9",
            "type": "arc",
            "c": 18,
            "a": 19,
            "b": 17,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a10",
            "type": "arc",
            "c": 20,
            "a": 19,
            "b": 21,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a11",
            "type": "arc",
            "c": 22,
            "a": 23,
            "b": 21,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a12",
            "type": "arc",
            "c": 24,
            "a": 23,
            "b": 25,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a13",
            "type": "arc",
            "c": 26,
            "a": 27,
            "b": 25,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a14",
            "type": "arc",
            "c": 28,
            "a": 27,
            "b": 29,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a15",
            "type": "arc",
            "c": 30,
            "a": 31,
            "b": 29,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a16",
            "type": "arc",
            "c": 32,
            "a": 31,
            "b": 33,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a17",
            "type": "arc",
            "c": 34,
            "a": 35,
            "b": 33,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a18",
            "type": "arc",
            "c": 36,
            "a": 35,
            "b": 37,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a19",
            "type": "arc",
            "c": 38,
            "a": 39,
            "b": 37,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a20",
            "type": "arc",
            "c": 40,
            "a": 39,
            "b": 41,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a21",
            "type": "arc",
            "c": 42,
            "a": 43,
            "b": 41,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a22",
            "type": "arc",
            "c": 44,
            "a": 43,
            "b": 45,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a23",
            "type": "arc",
            "c": 46,
            "a": 47,
            "b": 45,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a24",
            "type": "arc",
            "c": 48,
            "a": 47,
            "b": 49,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a25",
            "type": "arc",
            "c": 50,
            "a": 51,
            "b": 49,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a26",
            "type": "arc",
            "c": 52,
            "a": 51,
            "b": 53,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a27",
            "type": "arc",
            "c": 54,
            "a": 55,
            "b": 53,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a28",
            "type": "arc",
            "c": 56,
            "a": 55,
            "b": 57,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a29",
            "type": "arc",
            "c": 58,
            "a": 59,
            "b": 57,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a30",
            "type": "arc",
            "c": 60,
            "a": 59,
            "b": 61,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a31",
            "type": "arc",
            "c": 62,
            "a": 63,
            "b": 61,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a32",
            "type": "arc",
            "c": 64,
            "a": 63,
            "b": 65,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a33",
            "type": "arc",
            "c": 66,
            "a": 67,
            "b": 65,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a34",
            "type": "arc",
            "c": 68,
            "a": 67,
            "b": 69,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a35",
            "type": "arc",
            "c": 70,
            "a": 71,
            "b": 69,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a36",
            "type": "arc",
            "c": 72,
            "a": 71,
            "b": 73,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a37",
            "type": "arc",
            "c": 74,
            "a": 75,
            "b": 73,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a38",
            "type": "arc",
            "c": 76,
            "a": 75,
            "b": 77,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a39",
            "type": "arc",
            "c": 78,
            "a": 79,
            "b": 77,
            "construction": false,
            "fixed": true
          },
          {
            "id": "a40",
            "type": "arc",
            "c": 80,
            "a": 79,
            "b": 3,
            "construction": false,
            "fixed": true
          }
        ],
        "constraints": [
          {
            "id": "k1",
            "type": "fix",
            "p": 1
          },
          {
            "id": "k2",
            "type": "fix",
            "p": 2
          },
          {
            "id": "k3",
            "type": "fix",
            "p": 3
          },
          {
            "id": "k4",
            "type": "fix",
            "p": 4
          },
          {
            "id": "k5",
            "type": "fix",
            "p": 5
          },
          {
            "id": "k6",
            "type": "fix",
            "p": 6
          },
          {
            "id": "k7",
            "type": "fix",
            "p": 7
          },
          {
            "id": "k8",
            "type": "fix",
            "p": 8
          },
          {
            "id": "k9",
            "type": "fix",
            "p": 9
          },
          {
            "id": "k10",
            "type": "fix",
            "p": 10
          },
          {
            "id": "k11",
            "type": "fix",
            "p": 11
          },
          {
            "id": "k12",
            "type": "fix",
            "p": 12
          },
          {
            "id": "k13",
            "type": "fix",
            "p": 13
          },
          {
            "id": "k14",
            "type": "fix",
            "p": 14
          },
          {
            "id": "k15",
            "type": "fix",
            "p": 15
          },
          {
            "id": "k16",
            "type": "fix",
            "p": 16
          },
          {
            "id": "k17",
            "type": "fix",
            "p": 17
          },
          {
            "id": "k18",
            "type": "fix",
            "p": 18
          },
          {
            "id": "k19",
            "type": "fix",
            "p": 19
          },
          {
            "id": "k20",
            "type": "fix",
            "p": 20
          },
          {
            "id": "k21",
            "type": "fix",
            "p": 21
          },
          {
            "id": "k22",
            "type": "fix",
            "p": 22
          },
          {
            "id": "k23",
            "type": "fix",
            "p": 23
          },
          {
            "id": "k24",
            "type": "fix",
            "p": 24
          },
          {
            "id": "k25",
            "type": "fix",
            "p": 25
          },
          {
            "id": "k26",
            "type": "fix",
            "p": 26
          },
          {
            "id": "k27",
            "type": "fix",
            "p": 27
          },
          {
            "id": "k28",
            "type": "fix",
            "p": 28
          },
          {
            "id": "k29",
            "type": "fix",
            "p": 29
          },
          {
            "id": "k30",
            "type": "fix",
            "p": 30
          },
          {
            "id": "k31",
            "type": "fix",
            "p": 31
          },
          {
            "id": "k32",
            "type": "fix",
            "p": 32
          },
          {
            "id": "k33",
            "type": "fix",
            "p": 33
          },
          {
            "id": "k34",
            "type": "fix",
            "p": 34
          },
          {
            "id": "k35",
            "type": "fix",
            "p": 35
          },
          {
            "id": "k36",
            "type": "fix",
            "p": 36
          },
          {
            "id": "k37",
            "type": "fix",
            "p": 37
          },
          {
            "id": "k38",
            "type": "fix",
            "p": 38
          },
          {
            "id": "k39",
            "type": "fix",
            "p": 39
          },
          {
            "id": "k40",
            "type": "fix",
            "p": 40
          },
          {
            "id": "k41",
            "type": "fix",
            "p": 41
          },
          {
            "id": "k42",
            "type": "fix",
            "p": 42
          },
          {
            "id": "k43",
            "type": "fix",
            "p": 43
          },
          {
            "id": "k44",
            "type": "fix",
            "p": 44
          },
          {
            "id": "k45",
            "type": "fix",
            "p": 45
          },
          {
            "id": "k46",
            "type": "fix",
            "p": 46
          },
          {
            "id": "k47",
            "type": "fix",
            "p": 47
          },
          {
            "id": "k48",
            "type": "fix",
            "p": 48
          },
          {
            "id": "k49",
            "type": "fix",
            "p": 49
          },
          {
            "id": "k50",
            "type": "fix",
            "p": 50
          },
          {
            "id": "k51",
            "type": "fix",
            "p": 51
          },
          {
            "id": "k52",
            "type": "fix",
            "p": 52
          },
          {
            "id": "k53",
            "type": "fix",
            "p": 53
          },
          {
            "id": "k54",
            "type": "fix",
            "p": 54
          },
          {
            "id": "k55",
            "type": "fix",
            "p": 55
          },
          {
            "id": "k56",
            "type": "fix",
            "p": 56
          },
          {
            "id": "k57",
            "type": "fix",
            "p": 57
          },
          {
            "id": "k58",
            "type": "fix",
            "p": 58
          },
          {
            "id": "k59",
            "type": "fix",
            "p": 59
          },
          {
            "id": "k60",
            "type": "fix",
            "p": 60
          },
          {
            "id": "k61",
            "type": "fix",
            "p": 61
          },
          {
            "id": "k62",
            "type": "fix",
            "p": 62
          },
          {
            "id": "k63",
            "type": "fix",
            "p": 63
          },
          {
            "id": "k64",
            "type": "fix",
            "p": 64
          },
          {
            "id": "k65",
            "type": "fix",
            "p": 65
          },
          {
            "id": "k66",
            "type": "fix",
            "p": 66
          },
          {
            "id": "k67",
            "type": "fix",
            "p": 67
          },
          {
            "id": "k68",
            "type": "fix",
            "p": 68
          },
          {
            "id": "k69",
            "type": "fix",
            "p": 69
          },
          {
            "id": "k70",
            "type": "fix",
            "p": 70
          },
          {
            "id": "k71",
            "type": "fix",
            "p": 71
          },
          {
            "id": "k72",
            "type": "fix",
            "p": 72
          },
          {
            "id": "k73",
            "type": "fix",
            "p": 73
          },
          {
            "id": "k74",
            "type": "fix",
            "p": 74
          },
          {
            "id": "k75",
            "type": "fix",
            "p": 75
          },
          {
            "id": "k76",
            "type": "fix",
            "p": 76
          },
          {
            "id": "k77",
            "type": "fix",
            "p": 77
          },
          {
            "id": "k78",
            "type": "fix",
            "p": 78
          },
          {
            "id": "k79",
            "type": "fix",
            "p": 79
          },
          {
            "id": "k80",
            "type": "fix",
            "p": 80
          }
        ],
        "counters": {
          "a": 40,
          "k": 80,
          "p": 80
        }
      }
    },
    {
      "id": 4,
      "name": "Extrude1",
      "suppressed": false,
      "body_names": [
        "GT2_20T_Idler_9mm"
      ],
      "requested_body_names": [
        "GT2_20T_Idler_9mm"
      ],
      "param_names": [
        "d2"
      ],
      "component": 1,
      "type": "extrude",
      "sketch": 3,
      "profiles": {
        "type": "all"
      },
      "extent": {
        "distance": "tooth_w",
        "convention": "total_distance",
        "direction": "positive"
      },
      "operation": "new_body"
    },
    {
      "id": 5,
      "name": "Cylinder1",
      "suppressed": false,
      "param_names": [
        "d3",
        "d4"
      ],
      "component": 1,
      "type": "cylinder",
      "base": [0.0, 0.0, 0.0],
      "axis": [0.0, 0.0, 1.0],
      "radius": "flange_d / 2",
      "height": "flange_t",
      "operation": "join"
    },
    {
      "id": 6,
      "name": "Cylinder2",
      "suppressed": false,
      "param_names": [
        "d5",
        "d6"
      ],
      "component": 1,
      "type": "cylinder",
      "base": [0.0, 0.0, 11.0],
      "axis": [0.0, 0.0, 1.0],
      "radius": "bore_d",
      "height": "0.2 mm",
      "operation": "join"
    },
    {
      "id": 7,
      "name": "Cylinder3",
      "suppressed": false,
      "param_names": [
        "d7",
        "d8"
      ],
      "component": 1,
      "type": "cylinder",
      "base": [0.0, 0.0, -1.0],
      "axis": [0.0, 0.0, 1.0],
      "radius": "bore_d / 2",
      "height": "flange_t * 2 + tooth_w + 2 mm",
      "operation": "cut"
    },
    {
      "id": 8,
      "name": "TopFlange",
      "suppressed": false,
      "param_names": [
        "d9",
        "d10"
      ],
      "participants": [
        "GT2_20T_Idler_9mm"
      ],
      "type": "cylinder",
      "base": [
        0.0,
        0.0,
        "flange_t + tooth_w"
      ],
      "axis": [0.0, 0.0, 1.0],
      "radius": "flange_d / 2",
      "height": "flange_t",
      "operation": "join"
    },
    {
      "id": 9,
      "name": "TopBoreCut",
      "suppressed": false,
      "param_names": [
        "d11",
        "d12"
      ],
      "participants": [
        "GT2_20T_Idler_9mm"
      ],
      "type": "cylinder",
      "base": [
        0.0,
        0.0,
        "-1 mm"
      ],
      "axis": [0.0, 0.0, 1.0],
      "radius": "bore_d / 2",
      "height": "flange_t * 2 + tooth_w + 2 mm",
      "operation": "cut"
    }
  ],
  "next_id": 10,
  "reserved_body_names": [
    "Body1"
  ],
  "components": [
    {
      "id": 1,
      "identification_color_index": 0,
      "name": "GT2_20T_Idler_9mm",
      "parent": 0
    }
  ],
  "next_component_color_index": 1,
  "occurrences": [
    {
      "id": 2,
      "component": 1,
      "parent": 0,
      "name": "GT2_20T_Idler_9mm:1",
      "transform": [
        [1.0, 0.0, 0.0, 0.0],
        [0.0, 1.0, 0.0, 0.0],
        [0.0, 0.0, 1.0, 0.0],
        [0.0, 0.0, 0.0, 1.0]
      ],
      "grounded": false
    }
  ],
  "materials": {
    "GT2_20T_Idler_9mm": "Aluminum"
  }
}