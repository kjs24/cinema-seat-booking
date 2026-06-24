FROM tomcat:9.0-jdk17-temurin

ADD https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/9.3.0/mysql-connector-j-9.3.0.jar /usr/local/tomcat/lib/mysql-connector-j.jar

RUN rm -rf /usr/local/tomcat/webapps/ROOT
COPY src/main/webapp /usr/local/tomcat/webapps/ROOT
COPY src/main/java /tmp/src
COPY docker/start.sh /usr/local/bin/start.sh

RUN mkdir -p /usr/local/tomcat/webapps/ROOT/WEB-INF/classes \
    && javac -encoding UTF-8 \
       -cp "/usr/local/tomcat/lib/servlet-api.jar:/usr/local/tomcat/lib/mysql-connector-j.jar" \
       -d /usr/local/tomcat/webapps/ROOT/WEB-INF/classes \
       $(find /tmp/src -name "*.java") \
    && rm -rf /tmp/src \
    && chmod +x /usr/local/bin/start.sh

CMD ["/usr/local/bin/start.sh"]
