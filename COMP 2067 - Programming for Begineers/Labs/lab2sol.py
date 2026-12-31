# a.)
a = 15
print("The value of a is:", a)

# b.)
a = float(a)                     # This makes the a value to 15.0
print(f"a as a float is: {a}") 

# c.)
b = 3.756                        # Assigning b = 3.756
print(f"The value of b is: {b}")

# d.)
c = ((a ** b) * (b ** a))        # a^b = a ** b; b^a = b ** a 

# e.)
print(f"The value of c (a^b * b^a) is: {c}")

# f.)
print(f"c rounded to 1 decimal place: {round(c, 1)}") # Using round(variable, decimal place)
print(f"c rounded to the nearest integer: {round(c)}")

# g.)
result = b * b                   # Or you can use b ** 2

# h.)
print(f"The square of b to 2 decimal point is: {result:.2f}")  # We can use .2f meaning 2 decimal point and its float
