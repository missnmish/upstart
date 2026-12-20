#Task 01- First Rest Controller 
##Run
Windows:
'''bash
mvnw.cmd spring-boot:run

#task creates two endpoints on the TaskController mapped for /api/tasks
       #-the get endpoint which returns the list of the all tasks clearly in json dto
        #- the get/id endpoint that retrieves a single task selected through id
#used a java record as the response dto instead of exposing an entity
#kept sample data in memory for level 1 warmup