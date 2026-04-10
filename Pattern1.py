def priyanshi():
    # 1. Top Border: A single line of 18 continuous *
    print('*' * 18)

    stop = 1

    # 2. Upper Tapering Section (Inverted V Shape)
    # Two blocks of stars (left & right), decreasing from 7 stars each
    # Gap starts at 4 spaces, increases by 2 each row
    for rep in range(7):
        space = 4

        for i in range(7, stop - 1, -1):
            # Left stars
            print('*' * i, end='')

            # Spaces (gap)
            print(' ' * space, end='')

            # Right stars
            print('*' * i)

            space += 2

        if rep == 0:
            stop += 2
        else:
            stop += 1

    space = 4

    # 3. Middle Bridge Section: 5 rows, mostly 7 stars each side, one with 6
    for rep in range(5):
        if rep == 2:
            # Special middle row: 6 stars each side, increased gap
            print('*' * 6, end='')
            print(' ' * (space + 2), end='')
            print('*' * 6)
        else:
            # Regular: 7 stars each side
            print('*' * 7, end='')
            print(' ' * space, end='')
            print('*' * 7)

    # 4. Lower Section (Expanding / Reverse Taper) is handled in the loops above

if __name__ == "__main__":
    priyanshi()
