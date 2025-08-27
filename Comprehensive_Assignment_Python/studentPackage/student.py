class Student:
    def __init__(self, name, grade, age):
        self.name = name
        self.grade = grade
        self.age = age

    def display(self):
        print("Student Details:")
        print(f"Name : {self.name}")
        print(f"Grade: {self.grade}")
        print(f"Age  : {self.age}")

class School(Student):
    def SchoolStudentDisplay(self):
        print("School Student Details:")
        print(f"Name : {self.name}")
        print(f"Grade: {self.grade}")
        print(f"Age  : {self.age}")


# Creating object of Student class
student1 = Student("Srini", "A", 30)
student1.display()

print()

# Creating object of School class
school_student = School("Raj", "B", 28)
school_student.SchoolStudentDisplay()