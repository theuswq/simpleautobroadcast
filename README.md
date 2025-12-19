# SimpleAutoBroadcast

<div align="center">

![Minecraft](https://img.shields.io/badge/Minecraft-1.20+-green?style=for-the-badge&logo=minecraft)
![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Paper](https://img.shields.io/badge/Paper-API-blue?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

**Um plugin simples e profissional para enviar mensagens automáticas no chat do servidor Minecraft**

[Características](#-características) • [Instalação](#-instalação) • [Configuração](#-configuração) • [Comandos](#-comandos) • [Desenvolvedor](#-desenvolvedor)

</div>

---

## 📋 Sobre o Projeto

O **SimpleAutoBroadcast** é um plugin desenvolvido para servidores Minecraft (Paper/Spigot) que permite enviar mensagens automáticas no chat do servidor em intervalos configuráveis. Ideal para servidores Survival, SMP e qualquer tipo de servidor que precise comunicar informações importantes aos jogadores.

### ✨ Características

- ✅ **Envio Automático**: Mensagens enviadas automaticamente em intervalos configuráveis
- 🎨 **Suporte a Cores**: Use códigos de cor do Minecraft (`&a`, `&b`, `&e`, etc.)
- 🔄 **Dois Modos de Envio**:
  - **SEQUENTIAL**: Envia mensagens em ordem sequencial
  - **RANDOM**: Envia mensagens aleatoriamente
- 👥 **Apenas Jogadores Online**: Mensagens são enviadas somente para jogadores conectados
- ⚙️ **Fácil Configuração**: Arquivo `config.yml` simples e intuitivo
- 🔄 **Comando de Reload**: Recarregue a configuração sem reiniciar o servidor
- 🚀 **Performance Otimizada**: Código leve e eficiente, sem impacto no servidor
- 📦 **Sem Dependências**: Funciona sem plugins externos (PlaceholderAPI opcional)

---

## 🚀 Instalação

### Requisitos

- **Minecraft**: Versão 1.20 ou superior
- **Servidor**: Paper ou Spigot
- **Java**: Versão 17 ou superior

### Passos

1. Baixe a versão mais recente do plugin na seção [Releases](https://github.com/theuswq/simpleautobroadcast/releases)
2. Coloque o arquivo `.jar` na pasta `plugins` do seu servidor
3. Inicie ou reinicie o servidor
4. Configure o arquivo `config.yml` na pasta `plugins/SimpleAutoBroadcast/`
5. Use `/autobroadcast reload` para aplicar as mudanças

---

## ⚙️ Configuração

O arquivo `config.yml` é criado automaticamente na primeira execução. Aqui está um exemplo de configuração:

```yaml
broadcast:
  # Ativa ou desativa o sistema de broadcast
  enabled: true
  
  # Intervalo entre mensagens (em segundos)
  # 300 segundos = 5 minutos
  interval-seconds: 300
  
  # Modo de envio: SEQUENTIAL (sequencial) ou RANDOM (aleatório)
  mode: SEQUENTIAL
  
  # Lista de mensagens que serão enviadas
  # Use & para cores (ex: &a = verde, &b = azul claro, &e = amarelo)
  messages:
    - "&a&l════════════════════════════════"
    - "&a&lBem-vindo ao servidor!"
    - "&7Use &b/discord &7para entrar no nosso Discord"
    - "&7Respeite as regras e divirta-se!"
    - "&a&l════════════════════════════════"
    - "&e&lDICA: &7Use &b/help &7para ver todos os comandos disponíveis"
    - "&b&lEVENTO: &7Participe dos nossos eventos semanais!"
    - "&c&lATENÇÃO: &7Não use hacks ou você será banido permanentemente"
```

### Códigos de Cor

| Código | Cor | Código | Cor |
|--------|-----|--------|-----|
| `&0` | Preto | `&8` | Cinza Escuro |
| `&1` | Azul Escuro | `&9` | Azul |
| `&2` | Verde Escuro | `&a` | Verde |
| `&3` | Azul Claro | `&b` | Azul Claro |
| `&4` | Vermelho Escuro | `&c` | Vermelho |
| `&5` | Roxo | `&d` | Rosa |
| `&6` | Dourado | `&e` | Amarelo |
| `&7` | Cinza | `&f` | Branco |

### Formatação

- `&l` - **Negrito**
- `&o` - *Itálico*
- `&n` - <u>Sublinhado</u>
- `&m` - ~~Riscado~~
- `&k` - Texto aleatório
- `&r` - Resetar formatação

---

## 📝 Comandos

| Comando | Descrição | Permissão |
|---------|-----------|-----------|
| `/autobroadcast reload` | Recarrega a configuração do plugin | `simpleautobroadcast.admin` |
| `/autobroadcast status` | Mostra o status atual do plugin | `simpleautobroadcast.admin` |
| `/ab reload` | Alias para `/autobroadcast reload` | `simpleautobroadcast.admin` |
| `/broadcast reload` | Alias para `/autobroadcast reload` | `simpleautobroadcast.admin` |

### Permissões

- `simpleautobroadcast.admin` - Permite usar comandos administrativos (padrão: OP)

---

## 🖼️ Exemplos de Uso

### Exemplo 1: Mensagem de Boas-Vindas

```yaml
messages:
  - "&a&l════════════════════════════════"
  - "&a&lBem-vindo ao servidor!"
  - "&7Use &b/discord &7para entrar no nosso Discord"
  - "&a&l════════════════════════════════"
```

**Resultado no jogo:**
```
════════════════════════════════
Bem-vindo ao servidor!
Use /discord para entrar no nosso Discord
════════════════════════════════
```

### Exemplo 2: Dicas e Avisos

```yaml
messages:
  - "&e&lDICA: &7Use &b/help &7para ver todos os comandos"
  - "&b&lEVENTO: &7Participe dos nossos eventos semanais!"
  - "&c&lATENÇÃO: &7Não use hacks ou você será banido"
```

### Exemplo 3: Modo Aleatório

```yaml
broadcast:
  mode: RANDOM
  interval-seconds: 180
  messages:
    - "&aMensagem 1"
    - "&bMensagem 2"
    - "&eMensagem 3"
```

---

## 🏗️ Estrutura do Projeto

```
SimpleAutoBroadcast/
├── src/
│   └── main/
│       ├── java/
│       │   └── me/theuswq/simpleautobroadcast/
│       │       ├── SimpleAutoBroadcastPlugin.java
│       │       ├── broadcast/
│       │       │   └── BroadcastManager.java
│       │       └── commands/
│       │           └── AutoBroadcastCommand.java
│       └── resources/
│           ├── plugin.yml
│           └── config.yml
├── pom.xml
└── README.md
```

---

## 🛠️ Desenvolvimento

### Compilação

```bash
# Clone o repositório
git clone https://github.com/theuswq/simpleautobroadcast.git
cd simpleautobroadcast

# Compile o projeto
mvn clean package

# O arquivo .jar estará em target/SimpleAutoBroadcast-1.0.0.jar
```

### Tecnologias Utilizadas

- **Java 17**: Linguagem de programação
- **Maven**: Gerenciador de dependências e build
- **Paper API**: API do servidor Minecraft
- **Bukkit/Spigot**: Framework base

---

## 👨‍💻 Desenvolvedor

**theuswq**

- GitHub: [@theuswq](https://github.com/theuswq)
- Repositório: [simpleautobroadcast](https://github.com/theuswq/simpleautobroadcast)

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

---

## 🗺️ Roadmap

- [x] Sistema básico de broadcast
- [x] Modo sequencial e aleatório
- [x] Suporte a cores
- [x] Comando de reload
- [x] Comando de status
- [ ] Suporte a PlaceholderAPI
- [ ] Suporte a múltiplos grupos de mensagens
- [ ] Sistema de permissões por mensagem
- [ ] Integração com Discord (webhook)

---

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para:

1. Fazer um Fork do projeto
2. Criar uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abrir um Pull Request

---

## 📞 Suporte

Se você encontrar algum bug ou tiver sugestões, por favor abra uma [Issue](https://github.com/theuswq/simpleautobroadcast/issues) no GitHub.

---

<div align="center">

**Desenvolvido com ❤️ por theuswq**

⭐ Se este projeto foi útil para você, considere dar uma estrela!

</div>

