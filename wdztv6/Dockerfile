#设置基础镜像,如果本地没有该镜像，会从Docker.io服务器pull镜像
FROM openjdk:8
VOLUME /tmp
#同步时区
RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai  /etc/localtime

#RUN apk add --update font-adobe-100dpi ttf-dejavu fontconfig

#创建app目录,保存我们的代码
#RUN mkdir -p /home/src
#设置工作目录
#WORKDIR /data/src
#复制所有文件到 工作目录。
#COPY . /data/src
ADD /Users/ikd_205c/Documents/Work/kingsoft/wdztv6/target/wdztv6-0.0.1-SNAPSHOT.jar /wdztv6.jar
EXPOSE 9503
ENTRYPOINT ["java","-jar","/wdztv6.jar"]
