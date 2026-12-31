# Assignment #1 - 2067

# 1a.)
print("Question 1 - Solutions")
a = 8.35                                 # Assigning values
b = 7
c = 10.85

# b.)
print(f"The value of a is: {a} ")        #Float value using (f".. {var}")
print("The value of b is:", b)           #Integer so you can just print it normally
print(f"The value of c is: {c} ")

# c.)
ArithExpr = ((a * a) + b) / ((c ** (1/2)) * (a - b))
             # ^ is (a^2)    ^ is sqrt(c) instead of using a math library

# d.)
print(f"The result is: {ArithExpr} ")    #Printing the result 


# 2a.)
print("\nQuestion 2 - Solutions")
hours = {                                # dicts
    "mon": 8.0,
    "tue": 9.5,
    "wed": 6.0,
    "thu": 4.5,
    "fri": 5.8,
    "sat": 6.25,
    "sun": 2.5,
}
total_hrs = sum(hours.values())         # Caluclate the total hours with this function
print("The total number of hours worked by Sarah is:", round(total_hrs))

# b.)
weeknd_avg = (hours["sat"] + hours["sun"]) / 2         #Calculating the weekend average using the dicts
print("Average weekend hours:", round(weeknd_avg, 2))

# c.)
weekday_avg = (hours["mon"] + hours["tue"] + hours["wed"] + hours["thu"] + hours["fri"]) / 5   #Similar to b, finding weekday avg from the dicts function
print(f"Average weekday hours: {weekday_avg} ")

# d.)
Earnings = total_hrs * 22                # Hourly Rate is $22; 
print(f"The total earning for this week is: {Earnings}")

# 3
print("\nQuestion 3 - Solutions")
pi = 3.1415926535897932384643383          # PI constant for accuracy 

volume = 565
r = 5
h = (3 * volume) / (pi * r * r)           # Using Algebra to find h  :  565 = 1/3 * pi * (r * r) * h 
print(f"The height of the cone is: {h}")
