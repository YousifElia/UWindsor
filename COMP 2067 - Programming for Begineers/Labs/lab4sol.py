password = input("Enter a password (at least 8 characters): ")

# special = "!@#$%^&*()-_=+\|[]{};:/?.> "

if len(password) < 8:                                                       #2a
    print(f"{password} is too short to be a valid password.")               #bi
elif password.isalpha():  #.isalpha checks if string contains only letters                                              
    print("Your password is weak because it contains only letters.")        #bii
else: # we can also use(char in special for char in password): 
    print(f"{password} is a valid complex password.")                       #ci

    index_5 = password.find('5')  # Returns -1 if not found
    print(f"Index of first '5' in your password is: {index_5}")                                 #cii

#d print total length
print(f"Total number of characters in the password: {len(password)}")
