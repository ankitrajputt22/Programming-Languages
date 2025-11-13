











# import pandas
# pandas.read_csv()

# import math
# print(dir(math))
# print(type(math.nan))
# r=math.sqrt(9)
# print(int(r))

# from math import sqrt, pi
# r=sqrt(pi)
# print(r)
# print(int(r))

# from math import *
# print(sqrt(9))



# l1 = ["eat", "sleep", "repeat"]

# # printing the tuples in object directly
# for ele in enumerate(l1):
# 	print (ele,end=" ")
# print()
# # changing index and printing separately
# for count, ele in enumerate(l1, 100):
# 	print (count, ele)

# # getting desired output from tuple
# for count, ele in enumerate(l1):
# 	print(count)
# 	print(ele)







# marks=[12,34,56,7,8]
# print(enumerate(marks))
# # print(marks.enumerate())
# for tuple in enumerate(marks,start=4):
#     print(tuple, end=" ")

# l1 = ["eat", "sleep", "repeat"]
# s1 = "geek"

# # creating enumerate objects
# obj1 = enumerate(l1)
# obj2 = enumerate(s1)

# print ("Return type:", type(obj1))
# print (list(enumerate(l1,1)))

# # changing start index to 2 from 0
# print (list(enumerate(s1, 2)))




    



















# L--- Functions______________________________________________________________________________________________
# def my_function(*kids):
#   print("The youngest child is " + kids[2])
#   print(type(kids))

# my_function("Emil", "Tobias", "Linus")

# def my_function(**kid):
#     print("His last name is " + kid["lname"])
#     print(type(kid))
#     print(kid["fname"], kid["l"])
# my_function(fname = "Tobias", lname = "Refsnes",l="wheat")

# def myfunc():
# #   return lambda a : a * n
#     x=lambda a : a * 2
#     print(x(11))
    
# # mydoubler = myfunc(2)
# # mytripler = myfunc(3)

# # print(mydoubler(11)) 
# # print(mytripler(11))
# myfunc()

# def myfunc(n):
#   return lambda a : a * n

# mydoubler = myfunc(2)
# mytripler = myfunc(3)

# print(mydoubler(11))
# print(mytripler(11))


# def myfunc(a):
#   return len(a)

# x = map(myfunc, ('apple', 'banana', 'cherry'))

# print(x)

# #convert the map into a list, for readability:
# print(list(x))


# Python program to demonstrate working 
# of map. 

# Return double of n 
# def addition(n): 
# 	return n + n 

# # # We double all numbers using map() 
# # numbers = (1, 2, 3, 4) 
# # result = map(addition, numbers) 
# # print(list(result)) 
# numbers=(1,2,3,4)
# result= list(map(addition, numbers))
# print(result)


# Double all numbers using map and lambda 

# numbers = (1, 2, 3, 4) 
# result = map(lambda x: x + x, numbers) 
# print(list(result)) 



# Add two lists using map and lambda 

# numbers1 = [1, 2, 3] 
# numbers2 = [4, 5, 6] 

# result = map(lambda x, y: x + y, numbers1, numbers2) 
# print(list(result)) 


# # List of strings 
# l = ['sat', 'bat', 'cat', 'mat'] 

# # map() can listify the list of strings individually 
# test = list(map(list, l)) 
# print(test) 



# def myfunc(a, b):
#   return a + b

# x = map(myfunc, ('apple', 'banana', 'cherry'), ('orange', 'lemon', 'pineapple'))

# print(x)

# #convert the map into a list, for readability:
# print(list(x))



# Define a function that doubles even numbers and leaves odd numbers as is 
# def double_even(num): 
# 	if num % 2 == 0: 
# 		return num * 2
# 	else: 
# 		return num 

# # Create a list of numbers to apply the function to 
# numbers = [1, 2, 3, 4, 5] 
# # a=input("a: ",).split(sep=",")
# # numbers=list(a)
# # print(numbers)
# # Use map to apply the function to each element in the list 
# result = list(map(double_even, numbers)) 

# # Print the result 
# print(result) # [1, 4, 3, 8, 5]




# ages = [5, 12, 17, 18, 24, 32]
# def myFunc(x):
#   if x < 18:
#     return False
#   else:
#     return True
# adults = filter(myFunc, ages)
# a=list(adults)
# print(a)
# print(type(adults))
# l1=list()
# for x in adults:
#     # l1.append(x)
#     # print(l1)
#     print(x)



# # a list contains both even and odd numbers. 
# seq = [0, 1, 2, 3, 5, 8, 13]

# # result contains odd numbers of the list
# result = filter(lambda x: x % 2 != 0, seq)
# print(list(result))

# # result contains even numbers of the list
# result = filter(lambda x: x % 2 == 0, seq)
# print(list(result))



# # Define a function to check 
# # if a number is a multiple of 3
# def is_multiple_of_3(num):
# 	return num % 3 == 0


# # Create a list of numbers to filter
# numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

# # Use filter and a lambda function to
# # filter the list of numbers and only
# # keep the ones that are multiples of 3
# result = list(filter(lambda x: is_multiple_of_3(x), numbers))

# # Print the result
# print(result)



# num1=int(input("a"))
# num2=int(input("b"))
# l1=list()
# if num1>=num2:
#     for i in range(1,num1+1):
#         if num1%i==0 and num2%i==0:
#             l1.append(i)
#             print(l1)
# else:
#     for i in range(1, num2 +1):
#         if num1%i==0 and num2%i==0:
#             l1.append(i)
#             print(l1)  
# print("HCF ", l1[len(l1)-1])



# num1=int(input())
# num2=int(input())
# if num2>num1:
#     mn = num1
# else:
#     mn = num2

# for i in range(1, mn+1):
#     if num1%i==0 and num2%i==0:
#         hcf = i
# print("hcf", hcf)




# from functools import reduce
# num=[1,2,3,4]
# sum=reduce(lambda x,y: x+y ,num)
# print(sum)


# python code to demonstrate working of reduce() 

# # importing functools for reduce() 
# import functools 

# # initializing list 
# lis = [1, 3, 5, 6, 2] 

# # using reduce to compute sum of list 
# print("The sum of the list elements is : ", end="") 
# print(functools.reduce(lambda a, b: a+b, lis)) 

# # using reduce to compute maximum element from list 
# print("The maximum element of the list is : ", end="") 
# print(functools.reduce(lambda a, b: a if a > b else b, lis)) 



# # Function to add 2 
# # to a number 
# def add(x): 
# 	return x + 2

# # Function to multiply 
# # 2 to a number 
# def multiply(x): 
# 	return x * 2

# # Printing the result of 
# # composition of add and 
# # multiply to add 2 to a number 
# # and then multiply by 2 
# print("Adding 2 to 5 and multiplying the result with 2: ", 
# 	multiply(add(5))) 






# Function to combine two 
# function which it accepts 
# as argument 
# def composite_function(f, g): 
	
# 	return lambda x : f(g(x)) 

# # Function to add 2 
# def add(x): 
# 	return x + 2

# # Function to multiply 2 
# def multiply(x): 
# 	return x * 2

# # Function to subtract 2 
# def subtract(x): 
# 	return x - 1

# # Composite function returns 
# # a lambda function. Here 
# # add_subtract_multiply will 
# # store lambda x : multiply(subtract(add(x))) 
# add_subtract_multiply = composite_function(composite_function(multiply,subtract),  add) 
										
# print("Adding 2 to 5, then subtracting 1 and multiplying the result with 2: ", 	add_subtract_multiply(5)) 



