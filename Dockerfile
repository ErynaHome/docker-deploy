

# 빌드 단계
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY . .
RUN chmod +x ./mvnw
RUN ./mvnw clean package -DskipTests

# 실행 단계
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]







# JDK안에는 자바를 실행하는 java.exe프로그램 있어요!

# FROM eclipse-temurin:17-jdk

# WORKDIR /phonebook

# COPY target/Day71_springboot-0.0.1-SNAPSHOT.jar phone.jar

# CMD [ "java","-jar" ,"phone.jar" ]

# 도커로 Mysql이나 Redis를 써야할 때 
# 도커로 이미지가 만들어지면 localhost 단어 서버 자기 자신(spring boot mysql 없는데!)
# jar파일이 변경되면 다시 jar파일을 만들어야된다.
# 기존에 있던걸 지우지 않으면 중복이 되기때문에 기존걸 지운다!
