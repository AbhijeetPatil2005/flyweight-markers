## Overview & Context
### What is this assignment about?

 This is a Flyweight Design Pattern refactoring exercise. You have a CLI tool called GeoDash that renders map markers (like pins on Google Maps). The starter code is intentionally wasteful — every single marker creates its own MarkerStyle object, even when thousands of markers share the exact same style (e.g., "red pin, size 12, filled"). With 30,000 markers but only 96 possible style combinations (3 shapes × 4 colors × 4 sizes × 2 filled options), you're wasting memory by creating ~30,000 objects when ~96 would suffice.

### The Flyweight Pattern in one sentence:
>Share identical heavy objects instead of duplicating them. Separate what's shared (intrinsic) from what's unique (extrinsic).

### The Problem (Before Refactoring)
QuickCheck will confirm this — it counts unique object references using System.identityHashCode(). Before the fix, it reports ~20,000 unique instances. After the fix, it should report ≤ 96.

