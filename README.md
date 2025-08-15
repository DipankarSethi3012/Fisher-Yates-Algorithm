# Fisher-Yates-Algorithm

### Naive way (wrong way)

Some people might say:

“Just pick a random card and put it somewhere else again and again.”

The problem?
Some arrangements become more likely than others — that’s not fair.


## Instead of pulling cards randomly from the middle over and over, **Fisher–Yates says:**

  Line up all cards in order.
  [1, 2, 3, 4, 5]

  Start at the last card (position 4).
  Pick a random position from 0 to 4.
  Swap the card at the current position with the random one.

  Move one step left (position 3),
  Pick a random position from 0 to 3, swap.

  Repeat until you reach the start.


## Real-world analogy

Think about assigning random seats in a bus for 5 friends:

Step 1: All friends are sitting in their roll number order (1 to 5).

Step 2: Friend in the last seat randomly picks any seat (including their own) and swaps.

Step 3: Now the second-last friend picks from only the seats before them (so no undoing swaps at the end).

Step 4: Continue until the first friend — who now automatically gets the only seat left.

This way, every seat arrangement is equally possible.
