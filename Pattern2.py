def priyanshi():
    n = 8

    # 🔹 Top full lines
    for i in range(2):
        print("*" * (2 * n + 2))

    # 🔻 Top hollow decreasing part
    for i in range(n, 1, -1):
        print("*" * i + " " * (2 * (n - i) + 2) + "*" * i)

    # 🔹 Middle full lines
    for i in range(2):
        print("*" * (2 * n + 2))

    # 🔻 Middle hollow decreasing part
    for i in range(n, 3, -1):   # fixed typo here
        print("*" * i + " " * (2 * (n - i) + 2) + "*" * i)

    # 🔹 Bottom full lines
    for i in range(5):
        print("*" * (2 * n + 2))

    # 🔻 Bottom hollow decreasing part
    for i in range(n, 0, -1):
        print("*" * i + " " * (2 * (n - i) + 2) + "*" * i)


if __name__ == "__main__":
    priyanshi()