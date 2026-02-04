a="gahaha"
print(dir(a))




# import builtins
# print(dir(builtins))
# print()AQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQQEEEEEEE3
# print()
# import types

# builtin_function_names = [name for name, obj in vars(builtins).items() 
#                           if isinstance(obj, types.BuiltinFunctionType)]
# print(builtin_function_names)
# # list=[1,2,3,4]
# print(dir(list))
# # print(help(list))
# print(list.__dict__)
# L__ STRINGS_________________________________________________________________________________________
# a = "Hello, World!"
# print(a.upper())
# print(a.lower())
# a = " Hello, World! "
# print(a.strip()) # returns "Hello, World!"
# print(a.replace("H","L"))
# print(a.split(","))
# print(a.center(100))
# txt = "banana Ans APplE"
# z=a.center(100)
# print(len(z))
# quantity = 3
# itemno = 567
# price = 49.95003333333
# myorder = "I want {} pieces of item {} for {} dollars."
# print(myorder.format(quantity, itemno, price))
# print("I want {} pieces of item {} for {} dollars".format(quantity,itemno,price))

# quantity = 3
# itemno = 567
# price = 49.956666
# myorder = "I want to pay {2} dollars for {0} pieces of item {1}."
# print(myorder.format(quantity, itemno, price))
# txt = "The price is {:.2f} dollars"
# print(txt.format(price))

# myorder = "I have a {carname}, it is a {model}."
# print(myorder.format(carname = "Ford", model = "Mustang"))

# print("  Hello\rWord")
# print("Hello\n World")
# txt = "Hello\rld!"
# print(txt) 

# txt = "Hello, welcome to my world."    
# x = txt.index("x")
# print(x)
# txt = "Hello, welcome to my world."
# x = txt.find("z")
# print(x)

# Python - Modify Strings________________
# a = "Hello, World!"
# print(a.upper())
# print(a.lower())
# a = " Hello, World! "
# print(a.strip()) #The strip() method removes any whitespace from the beginning or the end:
# print(a.replace("H", "J"))
# print(a.split(","))   # returns ['Hello', ' World!']
# txt = "hello, and welcome to my world."
# x = txt.capitalize()
# print (x)
# x = txt.casefold()
# print(x)
# print(x.lower())
# print(txt.center(100))
# print(txt.center(100, "O"))
# print(txt.count("hello"))
# txt = "My name is Ståle"
# print(txt.encode(errors="ignore"))
# print(txt.endswith("."))
# txt = "H\te\tl\tl\to"
# x =  txt.expandtabs(2)
# print(x)


# txt = "apple#banana#cherry#orange"

# # setting the maxsplit parameter to 1, will return a list with 2 elements!
# x = txt.split("#", -1)

# print(x)







# L--List______________________________________________________________________________________________________________
# thislist = ["apple", "banana", "cherry", "orange", "kiwi", "mango"]
# thislist.remove("banana")
# print(f"REMOVE------{thislist}")
# thislist[1:3] = ["blackcurrant", "watermelon"]
# print(thislist)
# thislist.insert(5,"IIITH")
# print(thislist)
# thislist.append("orange")
# print(thislist)
# tropical = ["100", "200", "papaya"]
# thislist.extend(tropical)
# print(thislist)
# thistuple = ("kiwi", "orange")
# thislist.extend(thistuple)
# print(thislist)
# dictionary={"hello": "Ankit", "KYU":"Why"}
# thislist.extend(dictionary)
# print(thislist)
# thislist.pop(1)
# print(f"POP_______{thislist}")
# del thislist[0]
# print("DEL METHOD OF LIST-------",thislist)
# thislist.clear()
# print(thislist)
# [print(x) for x in thislist]

# fruits = ["apple", "banana", "cherry", "kiwi", "mango"]
# newlist = [x.upper() for x in fruits]
# print(newlist)

# fruits = ["apple", "banana", "cherry", "kiwi", "mango"]
# newlist = [x if x != "banana" else "orange" for x in fruits]
# print(newlist)

# thislist = ["orange", "mango", "kiwi", "pineapple", "banana"]
# thislist.sort()
# print(thislist)

# thislist = [100, 50, 65, 82, 23]
# thislist.sort(reverse=True)
# print(thislist)


# data= input(" data:").split(sep=",")
# l1=list(data)
# l2= list(map(int, l1))

# if  l2[0]==3 or l2[-1]==3:
#     print("t")
# else: 
#     print("f")








# L--- Tuples_______________________________________________________________________________________________





# L----DICTIONARIES_________________________________________________________________________________________
# thisdict =	{
#   "brand": "Ford",
#   "model": "Mustang",
#   "year": 1964
# }

# for x in thisdict.values():
#   print(x)
# print(thisdict)

# thisdict =	{
#   "brand": "Ford",
#   "model": "Mustang",
#   "year": 1964
# }
# for x in thisdict:
#     print(thisdict[x])

# thisdict =	{
#   "brand": "Ford",
#   "model": "Mustang",
#   "year": 1964
# }
# for x in thisdict.keys():
#   print(x)

# thisdict = dict(name = "John", age = 36, country = "Norway")
# print(thisdict) 
# p=thisdict["name"]
# print(p)

# thisdict =	{
#   "brand": "Ford",
#   "model": "Mustang",
#   "year": 1964
# }
# x = thisdict.get("model")
# print(x)

# car = {
# "brand": "Ford",
# "model": "Mustang",
# "year": 1964
# }
# x = car.keys()
# print(x) #before the change
# car["color"] = "white"
# print(x) #after the change

# thisdict = {
#   "brand": "Ford",
#   "model": "Mustang",
#   "year": 1964
# }
# x = thisdict.items()
# print(x)



















# # Fibonacci series
# k=int(input("k"))
# fibs=[0]
# p=0
# c=1
# temp=0
# i=0
# sum=0
# while(temp<=k):
#     print(c)
#     fibs.append(c)
#     temp=p+c
#     p=c
#     c=temp
# print(fibs)
# while(i<=len(fibs)):
#     # if (i%2==0):
#     sum=sum+fibs[i]
#     i=i+1
# print("sum:",sum)
# rows=5
# i=1
# while(i<=rows):
#     j=1
#     while(j<=i):
#         print("*")
#         j=j+1
#     i=i+1
# else:
#     print("end")
# Print Pascal's Triangle in Python

# input n
# n = 5

# iterarte upto n
# for i in range(n):
# # adjust space
# 	print(' '*(n-i), end='')

# 	# compute power of 11
# 	print(' '.join(map(str, str(11**i))))
# 	print(' '.join(map(str, str(11**i))))




