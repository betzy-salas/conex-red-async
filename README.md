# Getting Started

### Reference Documentation
* Para iniciar este servicio de tener instalado en su local kafka, zookeeper.
![img_1.png](img_1.png)

* En Kafka se debe haber creado un tópico. Con el siguiente comando puede probarlo
```
/opt/bitnami/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --create --topic payments-events --partitions 3 --replication-factor 1
```

* Adicionalmente debe tener instalado mongoBD y haber creado la bd event-logs
![img.png](img.png)

* Inicie el servicio
![img_2.png](img_2.png)

* Pruebe que el servicio esté suscrito como consumidor al tópico 

![img_3.png](img_3.png)

* Produzca en Kafka un evento con el siguiente comando y verifique que llegue el mensaje hacia mongodb
```
  /opt/bitnami/kafka/bin/kafka-console-producer.sh --bootstrap-server localhost:9092 --topic payments-events
```
![img_6.png](img_6.png)

![img_7.png](img_7.png)

![img_8.png](img_8.png)
