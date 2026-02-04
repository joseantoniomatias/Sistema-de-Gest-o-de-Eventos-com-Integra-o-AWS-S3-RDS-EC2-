# Sistema de Gest�o de Eventos com Integra��o AWS S3/RDS/EC2
Configuração da Infraestrutura Cloud
Para que este projeto funcione, os seguintes serviços foram configurados na AWS:

📦 1. AWS S3 (Storage)
Bucket: Criado para armazenar as imagens dos eventos.

Permissões: "Block all public access" desativado para permitir visualização das imagens.

Bucket Policy: Configurada para permitir s3:GetObject de forma pública.

JSON
{
    "Version": "2012-10-17",
    "Statement": [
        { 
          "Effect": "Allow", 
          "Principal": "*", 
          "Action": "s3:GetObject", 
          "Resource": "arn:aws:s3:::meu-projeto-eventos-matiashasle/*" 
        }
    ]
}
🗄️ 2. AWS RDS (Database)
Engine: PostgreSQL.

Security Group: Regras de entrada para a porta 5432 permitindo o acesso ao banco de dados.

Hibernate: Configurado com spring.jpa.hibernate.ddl-auto=update para criação automática das tabelas.

🖥️ 3. AWS EC2 (Hospedagem)
Sistema: Ubuntu Server.

Runtime: Java 21.

Security Group: Porta 8080 aberta para tráfego HTTP, permitindo o acesso à API.

🔒 Segurança de Credenciais
Por boas práticas de segurança, as chaves de acesso da AWS (access-key e secret-key) não estão expostas no código-fonte. Elas devem ser injetadas via variáveis de ambiente ou passadas como argumentos na execução do JAR:

Bash
java -jar app.jar --aws.access-key-id=SUA_CHAVE --aws.secret-access-key=SEU_SECRET
👤 Autor
Matias
