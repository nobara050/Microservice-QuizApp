USE master
GO
CREATE DATABASE QuestionService;
GO
USE QuestionService;
GO
CREATE USER questionService FOR LOGIN quizadmin;
ALTER ROLE db_owner ADD MEMBER questionService;
GO
USE QuestionService;
GO
CREATE TABLE dbo.question (
    id INT IDENTITY(1,1) PRIMARY KEY,
    category NVARCHAR(255),
    difficultylevel NVARCHAR(255),
    option1 NVARCHAR(255),
    option2 NVARCHAR(255),
    option3 NVARCHAR(255),
    option4 NVARCHAR(255),
    question_title NVARCHAR(255),
    right_answer NVARCHAR(255)
);
GO

INSERT INTO dbo.question
    (category, difficultylevel, option1, option2, option3, option4, question_title, right_answer)
VALUES
    ('Java','Easy','indicates specific to object','Independent of object','assigns at runtime','none','what the meaning of static?','Independent of object'),
    ('Java','Easy','try','catch','finally','extends','which block is used to run at anytime?','finally'),
    ('Java','Easy','-','+','*','@','which java keyword used to conacatenate strings','+'),
    ('Java','Easy','hashmap','ArrayList','Array','Linkedlist','which class implementation of dynamic array','ArrayList'),
    ('Java','Easy','try','catch','throw','throws','Which java keyword used to explicily throw an exception','throw'),
    ('Java','Easy','terminate loop','throw exception','not a keyword','create thread','what is the use of break','terminate loop'),
    ('Java','Easy','for loop','while loop','do while','switch loop','Which loop in java executed atleast once?','do while'),
    ('Python','Easy','set','tuple','list','array','In python which datatype is mutable','list'),
    ('Python','Easy','numpy','date and time','sys','array','In python which module is working for data and time','date and time'),
    ('Python','Easy','length()','len()','range()','add()','In python which functio is used to calculate length of list?','len()');
GO

USE master
GO
CREATE DATABASE QuizService;
GO
USE QuizService;
GO
CREATE USER quizService FOR LOGIN quizadmin;
ALTER ROLE db_owner ADD MEMBER quizService;
GO