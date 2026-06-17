# 💰 FinançaClara

> Sistema de Controle Financeiro Pessoal — Java 21 · Spring Boot · HTML5/JS · PostgreSQL · Koyeb · Netlify

---

## 📖 Sobre o Projeto

FinançaClara é uma aplicação web full-stack para controle financeiro pessoal. O usuário cadastra seu salário líquido mensal, registra gastos por categoria e define metas de poupança. O sistema calcula automaticamente quanto precisa guardar por mês para atingir cada objetivo e indica se a meta é viável com base no saldo disponível.

---

## 🛠️ Tech Stack

### Backend
| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Spring Boot | 3.3.x |
| Spring Security | JWT Stateless |
| Spring Data JPA | Hibernate |
| PostgreSQL Driver | Neon (serverless) |
| Maven | 3.x |

### Frontend
| Tecnologia | Detalhe |
|---|---|
| HTML5 + CSS3 | Sem framework |
| JavaScript | ES6+ — fetch() puro |
| Layout | Responsivo mobile-first |
| Moeda | BRL via Intl.NumberFormat pt-BR |

### Infraestrutura gratuita
| Camada | Serviço | Free Tier |
|---|---|---|
| Banco de dados | [Neon](https://neon.tech) | 512MB — permanente |
| Backend (API) | [Koyeb](https://koyeb.com) | Não dorme — permanente |
| Frontend | [Netlify](https://netlify.com) | Ilimitado — estático |

---

## 📁 Estrutura do Projeto

```
financaclara/
├── backend/
│   ├── src/main/java/com/financaclara/
│   │   ├── config/          # Security, CORS, JWT
│   │   ├── controller/      # Auth, Salario, Gasto, Meta, Resumo
│   │   ├── model/           # Entidades JPA
│   │   ├── repository/      # Interfaces Spring Data
│   │   ├── service/         # Regras de negócio
│   │   └── dto/             # Request / Response DTOs
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── application-prod.properties
│   ├── Dockerfile
│   └── pom.xml
└── frontend/
    ├── index.html           # Login / Cadastro
    ├── dashboard.html       # Visão geral
    ├── gastos.html          # Gestão de gastos
    ├── metas.html           # Planejador de metas
    ├── css/
    │   └── style.css
    └── js/
        ├── api.js           # Módulo central de fetch
        ├── auth.js
        ├── dashboard.js
        ├── gastos.js
        └── metas.js
```

---

## ✅ Funcionalidades

### Dashboard
- Cards: Salário Líquido, Total de Gastos, Saldo Disponível, Taxa de Poupança
- Gráfico de barras por categoria (CSS puro, sem biblioteca)
- Anel de progresso SVG animado para cada meta
- Navegação por mês/ano com setas

### Gestão de Gastos
- Cadastrar gasto: descrição, valor, categoria, mês/ano
- Listar, editar inline e excluir gastos
- Filtro por categoria + subtotal por categoria

### Planejador de Metas
- Definir: nome da meta, valor alvo (R$), prazo em meses
- Preview de cálculo antes de salvar
- Badge de viabilidade: ✅ Viável / ⚠️ Inviável
- Se inviável: sugestão automática do prazo mínimo necessário
- Registrar poupança mensal e acompanhar progresso com anel SVG

### Segurança
- Autenticação JWT (Bearer Token)
- Senha com BCryptPasswordEncoder
- Cada usuário acessa somente seus próprios dados

---

## 🗄️ Schema do Banco (PostgreSQL — Neon)

Execute no **SQL Editor** do Neon após criar o projeto:

```sql
CREATE TABLE usuarios (
    id        BIGSERIAL PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    email     VARCHAR(150) UNIQUE NOT NULL,
    senha     VARCHAR(255) NOT NULL,
    criado_em TIMESTAMP DEFAULT NOW()
);

CREATE TABLE salarios (
    id          BIGSERIAL PRIMARY KEY,
    usuario_id  BIGINT REFERENCES usuarios(id) ON DELETE CASCADE,
    valor       NUMERIC(12,2) NOT NULL,
    mes         INTEGER NOT NULL CHECK (mes BETWEEN 1 AND 12),
    ano         INTEGER NOT NULL,
    criado_em   TIMESTAMP DEFAULT NOW(),
    UNIQUE(usuario_id, mes, ano)
);

CREATE TABLE gastos (
    id          BIGSERIAL PRIMARY KEY,
    usuario_id  BIGINT REFERENCES usuarios(id) ON DELETE CASCADE,
    descricao   VARCHAR(150) NOT NULL,
    valor       NUMERIC(12,2) NOT NULL,
    categoria   VARCHAR(50) NOT NULL,
    mes         INTEGER NOT NULL CHECK (mes BETWEEN 1 AND 12),
    ano         INTEGER NOT NULL,
    criado_em   TIMESTAMP DEFAULT NOW()
);

CREATE TABLE metas (
    id              BIGSERIAL PRIMARY KEY,
    usuario_id      BIGINT REFERENCES usuarios(id) ON DELETE CASCADE,
    nome            VARCHAR(100) NOT NULL,
    valor_alvo      NUMERIC(12,2) NOT NULL,
    prazo_meses     INTEGER NOT NULL,
    valor_guardado  NUMERIC(12,2) DEFAULT 0,
    ativa           BOOLEAN DEFAULT TRUE,
    criado_em       TIMESTAMP DEFAULT NOW()
);
```

---

## 🔌 Endpoints da API

Todos os endpoints abaixo (exceto `/api/auth/**`) exigem header:
```
Authorization: Bearer <token>
```

### Auth — público
| Método | Rota | Body | Retorno |
|---|---|---|---|
| POST | `/api/auth/register` | `{ nome, email, senha }` | `{ token, nome }` |
| POST | `/api/auth/login` | `{ email, senha }` | `{ token, nome }` |

### Salário
| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/salario?mes=&ano=` | Buscar salário do mês |
| POST | `/api/salario` | Cadastrar `{ valor, mes, ano }` |
| PUT | `/api/salario/{id}` | Atualizar `{ valor }` |

### Gastos
| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/gastos?mes=&ano=` | Listar gastos do mês |
| POST | `/api/gastos` | Cadastrar `{ descricao, valor, categoria, mes, ano }` |
| PUT | `/api/gastos/{id}` | Editar gasto |
| DELETE | `/api/gastos/{id}` | Excluir gasto |

### Metas
| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/metas` | Listar todas as metas |
| POST | `/api/metas` | Criar `{ nome, valorAlvo, prazoMeses }` |
| PUT | `/api/metas/{id}/progresso` | Registrar `{ valorGuardado }` |
| DELETE | `/api/metas/{id}` | Excluir meta |

### Resumo (calculado)
| Método | Rota | Descrição |
|---|---|---|
| GET | `/api/resumo?mes=&ano=` | Resumo completo do mês |

**Resposta do `/api/resumo`:**
```json
{
  "salario": 5000.00,
  "totalGastos": 2700.00,
  "saldoDisponivel": 2300.00,
  "gastosPorCategoria": {
    "Moradia": 1400.00,
    "Alimentação": 600.00,
    "Transporte": 300.00,
    "Lazer": 400.00
  },
  "metas": [
    {
      "nome": "Reserva de Emergência",
      "valorAlvo": 30000.00,
      "prazoMeses": 18,
      "guardadoPorMesNecessario": 1667.00,
      "viavel": true,
      "mesesNecessarios": 18
    }
  ]
}
```

---

## 🔐 Variáveis de Ambiente

Configure no painel do **Koyeb** antes do deploy:

| Variável | Valor |
|---|---|
| `DATABASE_URL` | `jdbc:postgresql://<neon-host>/financaclara?sslmode=require` |
| `JWT_SECRET` | String aleatória de 256 bits |
| `ALLOWED_ORIGINS` | `https://<seu-app>.netlify.app` |

---

## 🚀 Deploy Passo a Passo

### 1. Neon — Banco de Dados
1. Acesse [neon.tech](https://neon.tech) e crie uma conta gratuita
2. Clique em **New Project** → nome: `financaclara`
3. Copie a connection string no formato `jdbc:postgresql://...`
4. Abra o **SQL Editor** e execute o schema completo acima

### 2. Koyeb — Backend
1. Acesse [koyeb.com](https://koyeb.com) e crie uma conta gratuita
2. **New Service** → GitHub → selecione o repositório `financaclara`
3. Em **Root Directory**, aponte para `/backend`
4. Koyeb detecta o `Dockerfile` automaticamente
5. Adicione as variáveis de ambiente: `DATABASE_URL`, `JWT_SECRET`, `ALLOWED_ORIGINS`
6. Clique em **Deploy** — aguarde o build (~3 min)
7. Copie a URL gerada (ex: `https://financaclara-xxx.koyeb.app`)

### 3. Netlify — Frontend
1. Em `frontend/js/api.js`, atualize `API_BASE` com a URL do Koyeb
2. Acesse [netlify.com](https://netlify.com) → arraste a pasta `/frontend` para o painel
3. Copie a URL do Netlify (ex: `https://financaclara.netlify.app`)
4. Volte ao Koyeb e atualize `ALLOWED_ORIGINS` com essa URL

---

## 💻 Rodando Localmente

### Backend (PowerShell)
```powershell
$env:DATABASE_URL="jdbc:postgresql://<neon-host>/financaclara?sslmode=require"
$env:JWT_SECRET="minhaChaveSecreta256bits"
$env:ALLOWED_ORIGINS="http://localhost:3000"

cd backend
.\mvnw spring-boot:run
```

### Frontend
```powershell
# Com Live Server no VS Code (recomendado)
# Ou via npx:
npx serve frontend -p 3000
```

Acesse: `http://localhost:3000`

---

## 🧮 Lógica de Cálculo das Metas

Implementada em `MetaService.java`:

```java
// Quanto guardar por mês
BigDecimal guardadoPorMes = meta.getValorAlvo()
    .divide(new BigDecimal(meta.getPrazoMeses()), 2, RoundingMode.CEILING);

// É viável com o saldo disponível atual?
boolean viavel = saldoDisponivel.compareTo(guardadoPorMes) >= 0;

// Se inviável, quantos meses seriam necessários?
int mesesNecessarios = viavel
    ? meta.getPrazoMeses()
    : meta.getValorAlvo()
        .divide(saldoDisponivel, 0, RoundingMode.CEILING)
        .intValue();
```

**Exemplo prático:**
- Meta: R$ 30.000 em 18 meses
- Necessário por mês: R$ 30.000 ÷ 18 = **R$ 1.667/mês**
- Saldo disponível: R$ 2.300 → ✅ **Viável**
- Sobra: R$ 633/mês após guardar

---

## 🎨 Design System (Frontend)

```css
--bg:      #0F1117   /* fundo principal */
--surface: #1A1D27   /* cards */
--border:  rgba(255,255,255,0.07)
--green:   #00C896   /* acento principal */
--blue:    #4F6EF7   /* informativo */
--red:     #F25C54   /* gastos / alerta */
--text:    #F0F0F0
--muted:   #6B7280
```

Fontes: **Space Grotesk** (títulos) + **Inter** (corpo) — Google Fonts

---

## 📌 Roadmap Futuro

- [ ] Exportar resumo mensal em PDF
- [ ] Gráfico de evolução patrimonial mês a mês
- [ ] Alertas quando gastos ultrapassam o orçamento definido
- [ ] Importar extrato bancário (CSV / OFX)
- [ ] Suporte multi-moeda (USD, EUR)

---

## 📄 Licença

MIT License — sinta-se livre para usar, modificar e distribuir.

---

<div align="center">
  Desenvolvido com ☕ e 💚 — <strong>FinançaClara</strong> © 2026
</div>
