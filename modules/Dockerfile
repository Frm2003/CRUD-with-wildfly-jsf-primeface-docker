FROM quay.io/wildfly/wildfly:latest-jdk21

# Criar diretório correto para o módulo dentro do container
RUN mkdir -p /opt/jboss/wildfly/modules/org/postgresql/main

# Copiar o driver e o module.xml para o local correto dentro do container
COPY postgresql-42.7.2.jar /opt/jboss/wildfly/modules/org/postgresql/main/
COPY module.xml /opt/jboss/wildfly/modules/org/postgresql/main/
#COPY target/wildFlyApp.war /opt/jboss/wildfly/standalone/deployments/

RUN /opt/jboss/wildfly/bin/add-user.sh admin Admin@123 --silent
