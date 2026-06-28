#!/usr/bin/env python3
"""Generates Coral Client texture assets (cape + mod icon).

Run with: python3 scripts/generate_textures.py
"""
import math
import os
from PIL import Image

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
ASSETS = os.path.join(ROOT, "src", "main", "resources", "assets", "coralclient")

CORAL = (255, 127, 80)
CORAL_DEEP = (224, 83, 60)
BLACK = (15, 15, 15)


def lerp(a, b, t):
    return tuple(int(a[i] + (b[i] - a[i]) * t) for i in range(3))


def generate_cape():
    """64x32 cape sheet: dark canvas with a vibrant coral wave."""
    w, h = 64, 32
    img = Image.new("RGBA", (w, h), (0, 0, 0, 0))
    px = img.load()

    # The visible cape body region in a 64x32 sheet is roughly x:1..11, y:1..17.
    # Fill the whole 0..21 x 0..17 block so back/sides also look themed.
    for y in range(h):
        for x in range(w):
            # Default fully transparent outside used regions.
            in_main = (1 <= x <= 21 and 1 <= y <= 17)
            in_top = (0 <= x <= 21 and 0 <= y <= 0)
            if not (in_main or in_top):
                continue
            # Vertical dark gradient base.
            base = lerp(BLACK, (28, 24, 24), y / h)
            # Diagonal coral wave.
            wave = math.sin((x * 0.6) + (y * 0.35)) * 0.5 + 0.5
            edge = math.sin((x - y) * 0.5) * 0.5 + 0.5
            intensity = max(0.0, wave * edge - 0.35)
            color = lerp(base, lerp(CORAL_DEEP, CORAL, wave), min(1.0, intensity * 1.8))
            px[x, y] = (color[0], color[1], color[2], 255)

    out = os.path.join(ASSETS, "textures", "capes", "coral_cape.png")
    os.makedirs(os.path.dirname(out), exist_ok=True)
    img.save(out)
    print("wrote", out)


def generate_icon():
    """128x128 mod icon: black tile with a coral 'C' wave mark."""
    size = 128
    img = Image.new("RGBA", (size, size), BLACK + (255,))
    px = img.load()
    cx, cy = size / 2, size / 2
    outer = 46
    inner = 30
    for y in range(size):
        for x in range(size):
            dx, dy = x - cx, y - cy
            dist = math.hypot(dx, dy)
            ang = math.atan2(dy, dx)
            # Draw a C-shaped ring (gap on the right side).
            in_ring = inner <= dist <= outer
            gap = (-0.6 < ang < 0.6)
            if in_ring and not gap:
                t = (dist - inner) / (outer - inner)
                color = lerp(CORAL, CORAL_DEEP, t)
                px[x, y] = color + (255,)
    out = os.path.join(ASSETS, "icon.png")
    img.save(out)
    print("wrote", out)


if __name__ == "__main__":
    generate_cape()
    generate_icon()
