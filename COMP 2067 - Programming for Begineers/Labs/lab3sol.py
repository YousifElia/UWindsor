# lab3sol.py  –  COMP-2067  Lab 3
# ----------------------------------------------------------------
# String & list practice (tasks a–h)
# ----------------------------------------------------------------
# NOTE: I mainly just tried to use all my knowledge to code this, I know some places could be worked on like the if statement could be a if (true) ...; but I tried to work on my skills and tried all the methods there are in python
# ----------------------------------------------------------------
# 2 a.)
fav_province = input("What is your favourite Canadian province or territory [lowercase, please :)]: \n").lower()
                # we use the input and lower() method to answer this 

print(f"Your Favourite Province/Territory is: {fav_province.upper()}")

# b.) I struggled with this alot I had no idea what this meant
new_province_str = fav_province.replace('e', '3', 1) 

print(f"With the first 'e' swapped for a '3': {new_province_str}")

# c.)
visit_year = int(input("What year did you first visit this province? \n"))


# I used an if/else statement to make sure the user inputs a value from 1980 - 2025 
if visit_year >= 1980 and visit_year <=2025: # I didn't know && isn't in python so I had to use "and"
    print(f"Nice, you visited {fav_province} in {visit_year}.") # had to use f string bc of an issue
else: # I did not know tha t your code won't run if you dont have the if and else lined up under eachother
    print("Please enter a year from 1980-2025.")
    # one extra chance (I didn't read the last sentence)
    visit_year = int(input("When did you first visit this province? "))

# d.)
geoList = ['Toronto', 'Vancouver', 'Calgary',
'Quebec City', 'Ottawa', 'Halifax', 1867, ['Niagara Falls',
'CN Tower']]
print("\nHere is a list that seems important:", geoList, "\n")

# e.)
print("Last two characters of the city at index 2 ('Calgary'):",geoList[2][-2:],"\n")
# we can use [] to find the index use slicing to slice the final two characters

# f.)
print("All elements of the list:",geoList[3:],"\n")
# using slicing we can do [start: end] and start = 3, end = end so leave it blank

# g.)
new_location = input("Name a Canadian city, province, or landmark you love: \n") # input from user
geoList.insert(0, new_location) # new location gets put at the front
print("Updated geoList: ", geoList, "\n") # prints updated geoList

# h.)

num_elements = len(geoList) # counts everything with the nested list, as one element

# Subtract that count from the year the user entered
result = visit_year - num_elements

# Display the outcomes
print(f"geoList currently contains {num_elements} elements.")
print(f"{visit_year} minus {num_elements} equals {result}.")
