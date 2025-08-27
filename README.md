Medical App (Prueba técnica)

Pequeña app de gestión: Médicos, Pacientes, Citas y Consultas.
Frontend: Angular • Backend: Spring Boot + MyBatis • DB: Oracle XE.

Requisitos:

Oracle XE 18c/21c

JDK 1.8+ y Maven 3.9+

Node 18+ y Angular CLI

Application.Properties:

spring.application.name=Prueba Tecnica
server.port=8081

spring.datasource.url=jdbc:oracle:thin:@localhost:1521/XEPDB1
spring.datasource.username=medical
spring.datasource.password=medical
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

mybatis.mapper-locations=classpath:/mappers/*.xml
mybatis.configuration.map-underscore-to-camel-case=true

app.cors.allowed-origins=http://localhost:4200


Abrir: http://localhost:4200


Qué se puede hacer:

Médicos: crear y listar (con DNI).

Pacientes: crear y listar (nombre, DNI, edad, antecedentes).

Citas: agendar con fecha, hora, medicoDni y pacienteDni.

Consultas: registrar para una cita por citaId o citaCodigo.

Historial: buscar por DNI o por nombre (médico/paciente).
