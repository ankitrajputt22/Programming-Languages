
# LIST____________________________________________________________________________________________________________________________________________


# # Python3 program to swap first and last element of a list_____________________________________________

# # Swap function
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





# # Python3 program to swap elements at given positions____________________________________________________

# # Swap function
# def swapPositions(list, pos1, pos2):
	
# 	# popping both the elements from list
# 	first_ele = list.pop(pos1) 
# 	second_ele = list.pop(pos2-1)
	
# 	# inserting in each others positions
# 	list.insert(pos1, second_ele) 
# 	list.insert(pos2, first_ele) 
	
# 	return list

# # Driver function
# List = [23, 65, 19, 90]
# pos1, pos2 = 1, 3

# print(swapPositions(List, pos1-1, pos2-1))

# l1=[12,35,9,56,24]
# def swaplist(list,pos1,pos2):
# 	temp=list[pos1]
# 	list[pos1]=list[pos2]
# 	list[pos2]=temp
# 	return list
# print("original list----",l1)
# print("swaplist---------", swaplist(l1,0,3))



# Reversing a list using slicing technique_______________________________________________________________________
# def Reverse(lst):
# 	new_lst = lst[::-1]
# 	return new_lst


# lst = [10, 11, 12, 13, 14, 15]
# print(Reverse(lst))




# l1=[1,2,3,4,5]
# def copy_list(list):
#     c1= l1[:]
#     return c1
# copy_list1=copy_list(l1)
# print(copy_list1)
# copy_list1[1]=23333
# print(copy_list1)
# print(l1)




# # Python code to count the number of occurrences
# def countX(lst, x):
# 	count = 0
# 	for ele in lst:
# 		if (ele == x):
# 			count = count + 1
# 	return count


# # Driver Code
# lst = [8, 6, 8, 10, 8, 20, 10, 8, 8]
# x = 8
# print('{} has occurred {} times'.format(x, countX(lst, x)))
# def count(list,x):
# 	count=0
# 	for element in list:
# 		if x==element:
# 			count=count+1
# 	return count

# print(count([1,2,3,4,5,6,7,1,2,1,1,1,1],1))
		



# # Python program to find the sum_______________________________________________________________________________
# # and average of the list

# L = [4, 5, 1, 2, 9, 7, 10, 8]


# # variable to store the sum of
# # the list
# count = 0

# # Finding the sum
# for i in L:
# 	count += i

# # divide the total elements by
# # number of elements
# avg = count/len(L)

# print("sum = ", count)
# print("average = ", avg)

# l1=[1,2,3,4,5,6,7,1,2,1,1,1,1]

# def sum_avg(list):
#     sum=0
#     for element in list:
#         sum+=element
#     len_list=len(l1)
#     avg=sum/len_list
#     print(sum,"    ",avg)
#     print(f"{avg:.4f}")
# sum_avg(l1)




# Python3 code to demonstrate ________________________________________________________________________________
# # Sum of number digits in List
# # using loop + str()

# # Initializing list
# test_list = [12, 67, 98, 34]

# # printing original list
# print("The original list is : " + str(test_list))

# # Sum of number digits in List
# # using loop + str()
# res = []
# for ele in test_list:
# 	sum = 0
# 	for digit in str(ele):
# 		sum += int(digit)
# 	res.append(sum)
	
# # printing result 
# print ("List Integer Summation : " + str(res))



# l1=[134,24,444,54,64,74,75]

# l2=[]
# for element in l1:
# 	sum=0
# 	str_element=str(element)
# 	for digit in str_element:
# 		sum=sum+int(digit)
# 	l2.append(sum)
# print(l2)




# # Python program to multiply all values in the___________________________________________________________________
# # list using traversal


# def multiplyList(myList):

# 	# Multiply elements one by one
# 	result = 1
# 	for x in myList:
# 		result = result * x
# 	return result


# # Driver code
# list1 = [1, 2, 3]
# list2 = [3, 2, 4]
# print(multiplyList(list1))
# print(multiplyList(list2))

# l1=[1,2,3,2,3,4,3]
# product=1
# for i in l1:
#     product=i*product
# print(product)




# Python program to find smallest 
# number in a list

# list of numbers
# list1 = [10, 20, 4, 45, 99]

# # sorting the list
# list1.sort()
# list2=[]
# for i in range(0,len(list1)):
#     list2.append(list1[i])
# print(list2)

# # printing the first element
# print("Smallest element is:", list1[0])



# Python3 code to demonstrate
# Matrix Product
# Using list comprehension + loop

# getting Product




# # Input matrices
# matrix1 = [[1, 2], [3, 4]]
# matrix2 = [[4, 5], [6, 7]]

# # Printing elements of matrix1
# print("Printing elements of first matrix")
# for row1 in matrix1:
# 	for row2 in matrix2:
# 		for element1 in row1:
# 			for element2 in row2:





    
# n=5
# for row in range(1,n+1):
#     for col in range(1,row+1):
#         print("*",end=" ")
#     for col in range (n-row+1,1,-1):
#         print(" ")


n=int(input("N:"))
# for row in range(1,n):
#     for col in range(1,row+2):
#         print("* ",end="")
#     print()
str1="*"
str2=" "
print(str1+str2)  
for i in range(2,n):
    print(str1 + str2*(2*i-3)+str1+str2)
if n!=1: 
    print((str1+str2)*n) 





# strr=input("str")
# b=list(enumerate(strr))
# print(b)


# a = 10
# def modify() :
#     a = a + 5
#     print(a)

# modify()