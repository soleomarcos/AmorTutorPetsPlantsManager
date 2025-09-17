# Project Brief: AmorTutorPetsPlantsManager

## Visão do Produto
Aplicativo para tutores de animais e plantas gerenciarem cuidados, registrar momentos e acompanhar saúde com suporte global multi-idioma.

## Objetivos Principais
1. Oferecer experiência unificada para pets/plantas
2. Monetização via AdMob + versão premium
3. Lançamento mundial com 4 idiomas nativos

## Público-Alvo
- Tutores de pets (cães, gatos, exóticos, animais de fazenda)
- Entusiastas de plantas domésticas
- Países prioritários: Brasil, EUA, Espanha, França

## Escopo Técnico
```mermaid
pie
    title Módulos
    "Perfis" : 25
    "Calendário" : 30
    "Momentos" : 20
    "Relatórios" : 15
    "Configurações" : 10
```

## Requisitos Críticos
| Categoria       | Funcionalidades                  |
|-----------------|----------------------------------|
| Perfis          | Fotos personalizadas, campos customizáveis, histórico médico |
| Calendário      | Lembretes inteligentes, visualização por pet/planta |
| Momentos        | Linha do tempo com fotos, compartilhamento |
| Premium         | Remoção de ads, backup em nuvem, relatórios avançados |

## Arquitetura
- **Frontend**: Android (Java) + Material Design 3
- **Backend**: Firebase (Auth, Firestore, Storage)
- **Monetização**: AdMob + Google Play Billing

## Roadmap V1
```mermaid
gantt
    title Cronograma V1
    dateFormat  YYYY-MM-DD
    section Core
    Perfis       :2025-10-01, 30d
    Calendário   :2025-10-15, 45d
    section Monetização
    AdMob        :2025-11-01, 15d
    Premium      :2025-11-10, 20d
```

## Métricas de Sucesso
- 100k downloads em 6 meses
- Avaliação ⭐4.5+ na Play Store
- 15% conversão para premium

## Riscos
1. Complexidade de suporte multi-espécie
2. Concorrência em apps de pets
3. Regulamentações de saúde animal por país
