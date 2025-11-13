class Bird:
    def __init__(self):
        print("There are many types of birds.")
	
    def flight(self):
	    print("Most of the birds can fly but some cannot.")

class sparrow(Bird):
    def flight(self):
        print("Sparrows can fly.")
	
class ostrich(Bird):
    def flight(self):
        print("Ostriches cannot fly.")
	
obj_bird = Bird()
obj_spr = sparrow()
obj_ost = ostrich()


obj_bird.flight()


obj_spr.flight()

obj_ost.flight()







# # Python program to 
# # demonstrate private members 

# # Creating a Base class 


# class Base: 
# 	def __init__(self): 
# 		self.a = "GeeksforGeeks"
# 		self.__c = "GeeksforGeeks"

# # Creating a derived class 
# class Derived(Base): 
# 	def __init__(self): 

# 		# Calling constructor of 
# 		# Base class 
# 		Base.__init__(self) 
# 		print("Calling private member of base class: ") 
# 		print(self.__c) 


# # Driver code 
# obj1 = Base() 
# print(obj1.a) 
# # print(obj1.__c)
# # Uncommenting print(obj1.c) will 
# # raise an AttributeError 
# obj2=Derived()
# # Uncommenting obj2 = Derived() will 
# # also raise an AttributeError as 
# # private member of base class 
# # is called inside derived class 






# class RecursiveFunction:
# 	def __init__(self, n):
# 		self.n = n
# 		print("Recursive function initialized with n =", n)

# 	def run(self, n=None):
# 		if n is None:
# 			n = self.n
# 		if n <= 0:
# 			return  
# 		print("Running recursive function with n =", n)
# 		self.run(n-1)

# 	def __del__(self):
# 		print("Recursive function object destroyed")

# # Create an object of the class
# obj = RecursiveFunction(5)

# # Call the recursive function
# obj.run()

# # Destroy the object
# del obj






# # Python program to illustrate destructor

# class Employee:

# 	# Initializing
# 	def __init__(self):
# 		print('Employee created')

# 	# Calling destructor
# 	def __del__(self):
# 		print("Destructor called")

# def Create_obj():
# 	print('Making Object...')
# 	obj = Employee()
# 	print('function end...')
# 	del obj

# print('Calling Create_obj() function...')
# obj = Create_obj()
# print('Program End...')





# # Python program to illustrate destructor
# class Employee:

# 	# Initializing
# 	def __init__(self):
# 		print('Employee created.')

# 	# Deleting (Calling destructor)
# 	def __del__(self):
# 		print('Destructor called, Employee deleted.')

# obj = Employee()
# del obj





# class GFG:
# 	def __init__(self, name, company):
# 		self.name = name
# 		self.company = company

# 	def __str__(self):
# 		return f"My name is {self.name} and I work in {self.company}."


# my_obj = GFG("John", "GeeksForGeeks")
# print(my_obj)
# obj2=GFG("sss","aaaa")
# print(obj2)





# # Python program to demonstrate private members
# # of the parent class

# class C(object):
# 	def __init__(self):
# 		self.c = 21

# 		# d is private instance variable
# 		self.__d = 42


# class D(C):
# 	def __init__(self):
# 		self.e = 84
# 		C.__init__(self)

# object1 = D()

# # produces an error as d is private instance variable
# print(object1.c)
# # print(object1.__d)







# # parent class
# class Person():
#     def __init__(self, name, age):
#         self.name = name
#         self.age = age

#     def display(self):
#         print(self.name, self.age)

# # child class
# class Student(Person):
#     def __init__(self, name, age):
#         self.sName = name
#         self.sAge = age
#         # inheriting the properties of parent class
#         super().__init__("Rahul", age)

#     def displayInfo(self):
#         print(self.sName, self.sAge)

# obj = Student("Mayank", 23)
# obj.display()
# obj.displayInfo()






# class A:
# 	def __init__(self, n):
# 		self.name = n

# # class B(A):
# # 	def __init__(self, roll):
# # 		self.roll = roll
# class B:
#     def __init__(self,roll) -> None:
#         self.roll=roll
#         A.__init__(self,"ak")
  

# object = B(23)
# object.name="ak"
# print(object.name)







# # Python code to demonstrate how parent constructors
# # are called.

# # parent class
# class Person(object):

# 	# __init__ is known as the constructor
# 	def __init__(self, name, idnumber):
# 		self.name = name
# 		self.idnumber = idnumber

# 	def display(self):
# 		print(self.name)
# 		print(self.idnumber)

# # child class
# class Employee(Person):
# 	def __init__(self, name, idnumber, salary, post):
#         self.salary=salary
#         self.post = post
#         # invoking the __init__ of the parent class
# 		Person.__init__(self, name, idnumber)
  

# # creation of an object variable or an instance
# a = Employee('Rahul', 886012, 200000, "Intern")

# # calling a function of the class Person using its instance
# a.display()





# # A Python program to demonstrate inheritance

# # Base or Super class. Note object in bracket.
# # (Generally, object is made ancestor of all classes)
# # In Python 3.x "class Person" is
# # equivalent to "class Person(object)"


# class Person(object):

# 	# Constructor
# 	def __init__(self, name):
# 		self.name = name

# 	# To get name
# 	def getName(self):
# 		return self.name

# 	# To check if this person is an employee
# 	def isEmployee(self):
# 		return False


# # Inherited or Subclass (Note Person in bracket)
# class Employee(Person):

# 	# Here we return true
# 	def isEmployee(self):
# 		return True


# # Driver code
# emp = Person("Geek1") # An Object of Person
# print(emp.getName(), emp.isEmployee())

# emp = Employee("Geek2") # An Object of Employee
# print(emp.getName(), emp.isEmployee())








# class person:
#     def __init__(self,name, id):
#         print("i am the boss")
#         self.name=name
#         self.id=id
#     def display(self):
#         print(self.name,self.id)
        
# class Emp(person):
#     # def __init__(self):
#     #     print("hello employee")
#     def empdetails(self,name):
#         self.name=name
#         print(self.name)
    
# emp1=person("ankit",234)
# emp1.display()
# emp2=Emp("ahs",34)
# emp2.display()
# emp2.empdetails("ak")





# class GFG:
# 	def __init__(self, name, company):
# 		self.nam = input()
# 		self.company = company

# 	def show(self):
# 		print("Hello my name is " + self.nam+" and I" +
# 			" work in "+self.company+".")


# obj = GFG(input(), input())
# obj.show()










# # Python3 program to
# # demonstrate instantiating
# # a class
# class Dog:

# 	# A simple class
# 	# attribute
# 	attr1 = "mammal"
# 	attr2 = "dog"

# 	# A sample method
# 	def fun(self):
# 		print("I'm a", self.attr1)
# 		print("I'm a", self.attr2)


# # Driver code
# # Object instantiation
# Rodger = Dog()

# # Accessing class attributes
# # and method through objects
# print(Rodger.attr1)
# print(Dog.attr1)
# Rodger.fun()






# class Dog:

# 	# class attribute
# 	attr1 = "mammal"

# 	# Instance attribute
# 	def __init__(self, name):
# 		self.name = name

# # Driver code
# # Object instantiation
# Rodger = Dog("Rodger")
# Tommy = Dog("Tommy")

# # Accessing class attributes
# print("Rodger is a {}".format(Dog.attr1))
# print("Tommy is also a {}".format(Tommy.__class__.attr1))

# # Accessing instance attributes
# print("My name is {}".format(Rodger.name))
# print("My name is {}".format(Tommy.name))






class student:
    def __init__(self,name,rollno) :
        self.name=name
        self.rollno=rollno
        # self.lap=self.laptop()
s=student("a",9)
print(s.name)
print(s.rollno)
#     def show(self):
#         print(self.name,self.rollno)
#     class laptop:
#         def __init__(self) -> None:
#             self.brand="hp"
#             self.cpu="i5"
#             self.ram="16"

# s1=student("ak",4)
# s2=student("sk",2)
# s1.show()
# s1.lap

























# class student:
#     school="Asian"
#     def __init__(self,m1,m2,m3):
#         self.m1=m1
#         self.m2=m2
#         self.m3=m3
    
#     def avg(self):
#         return (self.m1+self.m2+self.m3)/3
#     def get_m1(self):
#         return self.m1
#     def set_m1(self):
#         self.m1= int(input("m1: "))
#         return self.m1
#     @classmethod
#     def getschool(cls):
#         return cls.school
#     @staticmethod
#     def info():
#         print("This is student class in ABC")
    
    


# s1=student(34,45,67)
# s2=student(45,56,78)
# # print(s1.avg())
# # print(s1.set_m1())
# print(s1.getschool())
# print(student.getschool())
# student.info()

































# class cars:
#     wheels=4
#     def __init__(self):
#         self.mil=10
#         self.comp="BMW"

# c1=cars()
# c2=cars()
# c1.mil=8
# cars.wheels=56
# print(c1.comp,c1.mil,c1.wheels,cars.wheels)
# print(c2.comp,c2.mil,c2.wheels)












# class computer:
#     def __init__(self):
#         self.name="Ankit"
#         self.age=18    
#     def update(self):
#         self.age=14
#     def compare(self,other):
#         if self.age==other.age:
#             return True
#         else:
#             return False
# c1=computer()
# c2=computer()
# if c1!=c2:
#     print("y")
# # c1.age=30
# if c1.compare(c2):
#     print("difffff")
# else:
#     print("same")





# class computer:
#     def __init__(self,cpu,ram):
#         self.cpu=cpu
#         self.ram=ram
#         print("ILY")
        
#     def config(self):
#         print("15, 16gb, 17tb")
#         print("config is: ", self.cpu, self.ram)


      
# com1=computer("i5",16)
# com2=computer("Ryzen",36)
# com1.config()
# com2.config()















# class Person:
#   name = "Harry"
#   occupation = "Software Developer"
#   networth = 10
#   def info(self):
#     print(f"{self.name} is a {self.occupation}")


# a = Person()
# b = Person()
# c = Person()

# a.name = "Shubham"
# a.occupation = "Accountant"

# b.name = "Nitika"
# b.occupation = "HR"

# # print(a.name, a.occupation)
# a.info()
# b.info()
# c.info()



# class Details:
#     def __init__(self,animal,group):
#         self.animal=animal
#         self.grou=group

# obj1=Details("Anikit","aaa")
# print(obj1.animal)
# print(obj1.grou)



# class Myclass():
#     def __init__(self,value):
#         self.value=value

#     @property
#     def value(self):
#         return self.value


# class Employee:
#   def __init__(self,name,id):
#         self.name=name
#         self.id=id
#   def showdetails(self):
#       print(f"{self.name} id is {self.id}")
    
# a=Employee("Amit",45)
# print(a.name)
# print(a.showdetails())
        
