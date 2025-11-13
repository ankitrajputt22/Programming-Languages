# QUES_____________________________________________________________________________________
# n=5    #int(input("rows: "))
# for i in range(n+1,1,-1):               #Lower Triangle
#     print("*"*i)
# for i in range(1,n+1):                #Upper Triangle
#     print("*"*i)

# for i in range(n):                   
#     for j in range(i+1):
#         print("*", end="")
#     print()

# for i in range(n):                   
#     for j in range(i,n):
#         print("*", end="")
#     print()

# for i in range(n):                   
#     for j in range(i,n):
#         print("", end="")
#     for j in range(i+1):
#         print("*", end=" ")
#     print()





# Ques__________________________________________________________________________________
# def fact(n):
#     if n==0:
#         return 1
#     return n*fact(n-1)

# def power(n):
#     if n==0:
#         return 1
#     return 2*(2**(n-1))

# num=int(input("num: "))
# print(fact(num))
# print(power(num) )



# Ques_________________________________________________________________________________________________________
# list1=list((3,5,8,9))
# print(list1)
# print(list1[1])
# print(list1[1:2])
# if 3 in list1:
#     print("yes")
# i=0
# for i in range(0, len(list1)):
#     if i%2==0:
#         list1[i]="*"
# print(list1)


# Python3 program to swap first
# and last element of a list

# Swap function
# def swapList(newList):
# 	size = len(newList)
	
# 	# Swapping 
# 	temp = newList[0]
# 	newList[0] = newList[size - 1]
# 	newList[size - 1] = temp
	
# 	return newList
	
# # Driver code
# newList = [12, 35, 9, 56, 24]

# print(swapList(newList))


# Ques_____________________________________________________________________________________________
# l1=[1,10,9,[3,5,7],[2,4,[3,5]]]
# len=len(l1)
# sum=0
# for i in l1:
#     if type(i)==type(l1):
#         z=i
#         for j in l1[z]:
#             sum=sum+l1[j]
#     else:
#         sum=sum+i
# print(sum)

# Get a list of elements from the user
# elements = input("Enter a list of elements separated by spaces: ").split()

# # 12   print(f"Error: Index {index} is out of range. Valid indices are from 0 to {len(elements) - 1}.")


# # Get a list of elements from the user
# elements = input("Enter a list of elements separated by spaces: ").split()

# # Get the index from the user
# try:
#     index = int(input("Enter an index: "))
# except ValueError:
#     print("Error: Please enter a valid integer index.")
#     exit()

# # Check if the index is in a valid range
# if 0 <= index < len(elements):
#     elements_list = list(elements)  # Convert the space-separated string to a list
#     print("List Elements:")
#     for i, element in enumerate(elements_list):
#         print(f"{i}: {element}")
#     print(f"Element at index {index}: {elements_list[index]}")
# else:
#     print(f"Error: Index {index} is out of range. Valid indices are from 0 to {len(elements) - 1}.")


# elements = input("data: ").split(sep=",")
# elements_list = list(elements)
# print("list: ",elements_list)
# index=int(input("index: "))

# if -(len(elements)) <= index < len(elements):
#     print("element: ", elements_list[index])
# else:
#     print("invalid")



# # Taking user input to create a list
# user_input = input("data: ").split(sep=",")
# # user_list = [int(item) for item in user_input.split()]
# user_list = list(user_input)
# print(user_list)
# # Checking if the list is not empty
# if user_list:
#     # Comparing the first and last elements
#     first_element = user_list[0]
#     last_element = user_list[-1]

#     if first_element > last_element:
#         print("The largest element is:", first_element)
#     elif last_element > first_element:
#         print("The largest element is:", last_element)
#     else:
#         print("The first and last elements are equal and the largest with a value of:", first_element)
# else:
#     print("The list is empty.")


# UNIT3__________________________________________________________________________________________________________

# def a(*,isRich, isYoung,isHandsome):
#     if isRich:
#         print("rich")
#     if isHandsome:
#         print("handsome")
#     if isYoung:
#         print("Young")
# a(isRich=True,isHandsome=True,isYoung=True)


# def mysum(a,):
#     sum=0
#     for i in a:
#         sum+=i
#     print("sum", sum)
# mysum(2,3,4,5,6,7,8,1)



# def mysum(a,b,c):
#     sum=0
#     print(a)
#     print(b)
#     print(c)
# mysum(6,3,a=4)


# z= lambda x:x**1/3
# print(f"cube root : { z(27): .3f}")

# print(45, end=",")
# print(56)

n=5
# for i in range(1,n+1):
#     for j in range(1,n-i+1):
#         print("_", end="")
#     for j in range(1,i+1):
#         print("&",end="")
#     print()

# print()
# print()
for i in range(1,n+1):
    for j in range(n+1,i,-1):
        print("*",end="")
    for j in range(1,i):
        print("_", end="")
    print()