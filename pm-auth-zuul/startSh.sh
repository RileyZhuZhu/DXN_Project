DATE=$(date +%Y%m%d%H%M)
export JAVA_HOME PATH CLASSPATH
JAVA_HOME=/usr/bin/java
PATH=$JAVA_HOME/bin:$JAVA_HOME/jre/bin:$PATH
CLASSPATH=.:$JAVA_HOME/lib:$JAVA_HOME/jre/lib:$CLASSPATH
DIR=/home/HSservice
pmdbJARFILE=pm-basic-data-0.0.1-SNAPSHOT.jar
eurekaJARFILE=pm-eureka-0.0.1-SNAPSHOT.jar
pmauthJARFILE=pm-auth-zuul-0.0.1-SNAPSHOT.jar
if [ ! -d $DIR/backup ];then
   mkdir -p $DIR/backup
fi
cd $DIR
ps -ef | grep $pmdbJARFILE | grep -v grep | awk '{print $2}' | xargs kill -9
ps -ef | grep $pmauthJARFILE | grep -v grep | awk '{print $2}' | xargs kill -9
ps -ef | grep $eurekaJARFILE | grep -v grep | awk '{print $2}' | xargs kill -9
pwd
mv $pmdbJARFILE backup/$pmdbJARFILE$DATE
mv $eurekaJARFILE backup/$eurekaJARFILE$DATE
mv $pmauthJARFILE backup/$pmauthJARFILE$DATE
mv -f /home/jenkins-in/pm-basic-data/target/$pmdbJARFILE .
mv -f /home/jenkins-in/pm-eureka/target/$eurekaJARFILE .
mv -f /home/jenkins-in/pm-auth-zuul/target/$pmauthJARFILE .
java -jar $eurekaJARFILE > eurekaOut.log &
java -jar $pmauthJARFILE > authOut.log &
java -jar $pmdbJARFILE > dbOut.log &
if [ $? = 0 ];then
        sleep 30
        tail -n 50 out.log
fi
cd backup/
ls -lt|awk 'NR>5{print $NF}'|xargs rm -rf