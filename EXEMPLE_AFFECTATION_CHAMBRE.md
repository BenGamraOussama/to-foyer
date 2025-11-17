# Guide Complet : Affectation d'une Chambre à un Bloc (Foyer)

## 📋 Architecture

Dans l'étude de cas Foyer, la hiérarchie est la suivante :
```
Université (OneToOne) ↔ Foyer (OneToMany) → Bloc (OneToMany) → Chambre
```

**Important :** Une chambre est affectée à un **Bloc**, et le bloc appartient à un **Foyer**.

---

## 🔧 Implémentation

### 1️⃣ Méthode dans le Service

**Fichier:** `ChambreServiceImpl.java`

```java
@Override
public Chambre affecterChambreABloc(Long idChambre, Long idBloc) {
    // Étape 1 : Récupérer la chambre
    Chambre chambre = chambreRepository.findById(idChambre)
            .orElseThrow(() -> new RuntimeException("Chambre avec l'ID " + idChambre + " introuvable"));

    // Étape 2 : Récupérer le bloc
    Bloc bloc = blocRepository.findById(idBloc)
            .orElseThrow(() -> new RuntimeException("Bloc avec l'ID " + idBloc + " introuvable"));

    // Étape 3 : Affecter le bloc à la chambre (relation ManyToOne)
    chambre.setBloc(bloc);

    // Étape 4 : Sauvegarder la chambre avec la nouvelle affectation
    return chambreRepository.save(chambre);
}
```

### 2️⃣ Endpoint REST dans le Contrôleur

**Fichier:** `ChambreController.java`

```java
/**
 * Affecter une chambre à un bloc
 * Exemple: PUT /chambre/5/affecter-bloc/2
 */
@PutMapping("/{chambre-id}/affecter-bloc/{bloc-id}")
public ChambreDTO affecterChambreABloc(
        @PathVariable("chambre-id") Long idChambre,
        @PathVariable("bloc-id") Long idBloc) {
    Chambre chambre = chambreService.affecterChambreABloc(idChambre, idBloc);
    return chambreMapperMS.toDTO(chambre);
}
```

---

## 🚀 Utilisation avec Postman / cURL

### Exemple 1 : Affecter la chambre 5 au bloc 2

#### Requête HTTP
```http
PUT http://localhost:8089/foyer/chambre/5/affecter-bloc/2
```

#### cURL
```bash
curl -X PUT "http://localhost:8089/foyer/chambre/5/affecter-bloc/2"
```

#### Réponse attendue (200 OK)
```json
{
  "idChambre": 5,
  "numeroChambre": 101,
  "typeC": "SIMPLE",
  "blocId": 2,
  "blocNom": "Bloc B",
  "nombreReservations": 0
}
```

---

## 📊 Flux Détaillé de l'Affectation

### Étape par Étape

#### 1. **État Initial**
```
Chambre 5:
  - numeroChambre: 101
  - typeC: SIMPLE
  - bloc: null (non affectée)

Bloc 2:
  - nomBloc: "Bloc B"
  - capaciteBloc: 50
  - foyer: Foyer{id: 1, nom: "Foyer Universitaire"}
```

#### 2. **Appel de l'API**
```
PUT /chambre/5/affecter-bloc/2
```

#### 3. **Traitement dans le Service**
```java
// Récupération de la chambre
Chambre chambre = chambreRepository.findById(5);
// → Chambre{id: 5, numero: 101, type: SIMPLE, bloc: null}

// Récupération du bloc
Bloc bloc = blocRepository.findById(2);
// → Bloc{id: 2, nom: "Bloc B", capacite: 50, foyer: Foyer{...}}

// Affectation
chambre.setBloc(bloc);
// → Chambre{id: 5, numero: 101, type: SIMPLE, bloc: Bloc{id: 2, ...}}

// Sauvegarde
chambreRepository.save(chambre);
// → Mise à jour dans la BD : UPDATE chambre SET bloc_id = 2 WHERE id_chambre = 5
```

#### 4. **État Final**
```
Chambre 5:
  - numeroChambre: 101
  - typeC: SIMPLE
  - bloc: Bloc{id: 2, nom: "Bloc B"}  ✅ Affectée !

Bloc 2:
  - chambres: [Chambre{id: 5, ...}, ...]  ✅ Contient maintenant la chambre 5
```

---

## 🎯 Scénarios Pratiques

### Scénario 1 : Créer et affecter une chambre en une fois

#### Option A : Utiliser le DTO avec blocId
```http
POST http://localhost:8089/foyer/chambre
Content-Type: application/json

{
  "numeroChambre": 205,
  "typeC": "DOUBLE",
  "blocId": 3
}
```

**Note :** Cette approche nécessite de modifier le service pour gérer l'affectation lors de la création.

#### Option B : Créer puis affecter (2 appels)
```http
# 1. Créer la chambre
POST http://localhost:8089/foyer/chambre
Content-Type: application/json

{
  "numeroChambre": 205,
  "typeC": "DOUBLE"
}

# Réponse: {"idChambre": 10, "numeroChambre": 205, "typeC": "DOUBLE", "blocId": null}

# 2. Affecter au bloc
PUT http://localhost:8089/foyer/chambre/10/affecter-bloc/3

# Réponse: {"idChambre": 10, "numeroChambre": 205, "typeC": "DOUBLE", "blocId": 3, "blocNom": "Bloc C"}
```

---

### Scénario 2 : Changer une chambre de bloc

#### Situation
- Chambre 7 est actuellement dans Bloc 2
- On veut la déplacer vers Bloc 4

#### Requête
```http
PUT http://localhost:8089/foyer/chambre/7/affecter-bloc/4
```

#### Ce qui se passe
```java
// La chambre est récupérée avec son ancien bloc
Chambre chambre = findById(7);
// chambre.bloc = Bloc{id: 2}

// Le nouveau bloc est récupéré
Bloc nouveauBloc = findById(4);

// Mise à jour de la relation
chambre.setBloc(nouveauBloc);
// chambre.bloc = Bloc{id: 4}  ✅ Changement effectué

// Sauvegarde
save(chambre);
// BD: UPDATE chambre SET bloc_id = 4 WHERE id_chambre = 7
```

---

### Scénario 3 : Retirer une chambre d'un bloc

Pour retirer une chambre d'un bloc (la rendre non affectée), vous pouvez créer un endpoint supplémentaire :

#### Service
```java
@Override
public Chambre desaffecterChambre(Long idChambre) {
    Chambre chambre = chambreRepository.findById(idChambre)
            .orElseThrow(() -> new RuntimeException("Chambre introuvable"));
    
    chambre.setBloc(null);  // Retirer l'affectation
    
    return chambreRepository.save(chambre);
}
```

#### Contrôleur
```java
@PutMapping("/{chambre-id}/desaffecter")
public ChambreDTO desaffecterChambre(@PathVariable("chambre-id") Long idChambre) {
    Chambre chambre = chambreService.desaffecterChambre(idChambre);
    return chambreMapperMS.toDTO(chambre);
}
```

#### Utilisation
```http
PUT http://localhost:8089/foyer/chambre/5/desaffecter
```

---

## 🔍 Vérification de l'Affectation

### Via l'API : Récupérer les détails d'une chambre
```http
GET http://localhost:8089/foyer/chambre/5
```

**Réponse :**
```json
{
  "idChambre": 5,
  "numeroChambre": 101,
  "typeC": "SIMPLE",
  "blocId": 2,
  "blocNom": "Bloc B",
  "nombreReservations": 0
}
```

### Via l'API : Récupérer toutes les chambres d'un bloc

Vous pouvez ajouter une méthode dans `BlocController` :

```java
@GetMapping("/{bloc-id}/chambres")
public List<ChambreDTO> getChambresParBloc(@PathVariable("bloc-id") Long idBloc) {
    Bloc bloc = blocService.findBloc(idBloc);
    if (bloc != null && bloc.getChambres() != null) {
        return chambreMapperMS.toDTOList(new ArrayList<>(bloc.getChambres()));
    }
    return new ArrayList<>();
}
```

**Utilisation :**
```http
GET http://localhost:8089/foyer/bloc/2/chambres
```

---

## ⚠️ Gestion des Erreurs

### Erreur 1 : Chambre inexistante
```http
PUT http://localhost:8089/foyer/chambre/999/affecter-bloc/2
```

**Réponse (500 Internal Server Error) :**
```json
{
  "timestamp": "2025-11-10T18:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Chambre avec l'ID 999 introuvable",
  "path": "/foyer/chambre/999/affecter-bloc/2"
}
```

### Erreur 2 : Bloc inexistant
```http
PUT http://localhost:8089/foyer/chambre/5/affecter-bloc/999
```

**Réponse (500 Internal Server Error) :**
```json
{
  "timestamp": "2025-11-10T18:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Bloc avec l'ID 999 introuvable",
  "path": "/foyer/chambre/5/affecter-bloc/999"
}
```

### Amélioration : Exceptions Personnalisées

Pour une meilleure gestion des erreurs, créez des exceptions personnalisées :

```java
// EntityNotFoundException.java
public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}

// Dans le service
@Override
public Chambre affecterChambreABloc(Long idChambre, Long idBloc) {
    Chambre chambre = chambreRepository.findById(idChambre)
            .orElseThrow(() -> new EntityNotFoundException("Chambre avec l'ID " + idChambre + " introuvable"));
    
    Bloc bloc = blocRepository.findById(idBloc)
            .orElseThrow(() -> new EntityNotFoundException("Bloc avec l'ID " + idBloc + " introuvable"));
    
    chambre.setBloc(bloc);
    return chambreRepository.save(chambre);
}
```

---

## 📊 Diagramme de Séquence

```
Client          Controller          Service              Repository          BD
  |                 |                   |                      |             |
  |--PUT /5/bloc/2->|                   |                      |             |
  |                 |                   |                      |             |
  |                 |--affecterChambre->|                      |             |
  |                 |                   |                      |             |
  |                 |                   |--findById(5)-------->|             |
  |                 |                   |                      |--SELECT---->|
  |                 |                   |                      |<--Chambre---|
  |                 |                   |<--Chambre------------|             |
  |                 |                   |                      |             |
  |                 |                   |--findById(2)-------->|             |
  |                 |                   |                      |--SELECT---->|
  |                 |                   |                      |<--Bloc------|
  |                 |                   |<--Bloc---------------|             |
  |                 |                   |                      |             |
  |                 |                   |--chambre.setBloc(bloc)             |
  |                 |                   |                      |             |
  |                 |                   |--save(chambre)------>|             |
  |                 |                   |                      |--UPDATE---->|
  |                 |                   |                      |<------------|
  |                 |                   |<--Chambre------------|             |
  |                 |                   |                      |             |
  |                 |<--Chambre---------|                      |             |
  |                 |                   |                      |             |
  |                 |--toDTO(chambre)---|                      |             |
  |                 |<--ChambreDTO------|                      |             |
  |                 |                   |                      |             |
  |<--ChambreDTO----|                   |                      |             |
  |                 |                   |                      |             |
```

---

## 🧪 Tests avec Postman

### Collection Postman : Affectation Chambre

#### 1. **Créer une chambre**
```
POST http://localhost:8089/foyer/chambre
Body (JSON):
{
  "numeroChambre": 301,
  "typeC": "TRIPLE"
}
```

#### 2. **Affecter au bloc 1**
```
PUT http://localhost:8089/foyer/chambre/{{chambreId}}/affecter-bloc/1
```

#### 3. **Vérifier l'affectation**
```
GET http://localhost:8089/foyer/chambre/{{chambreId}}
```

#### 4. **Changer de bloc (vers bloc 3)**
```
PUT http://localhost:8089/foyer/chambre/{{chambreId}}/affecter-bloc/3
```

#### 5. **Vérifier le changement**
```
GET http://localhost:8089/foyer/chambre/{{chambreId}}
```

---

## 💡 Bonnes Pratiques

### ✅ À Faire
1. **Valider les IDs** avant de faire les requêtes en BD
2. **Utiliser des exceptions personnalisées** pour une meilleure gestion des erreurs
3. **Logger les affectations** pour la traçabilité
4. **Vérifier les contraintes métier** (ex: capacité du bloc non dépassée)
5. **Utiliser des transactions** pour les opérations complexes

### ❌ À Éviter
1. Ne pas affecter une chambre sans vérifier l'existence du bloc
2. Ne pas retourner des entités complètes (utiliser les DTOs)
3. Ne pas oublier de sauvegarder après modification
4. Ne pas ignorer les relations bidirectionnelles

---

## 🔄 Relation Bidirectionnelle

Dans votre modèle, la relation est **bidirectionnelle** :
- `Chambre` a un champ `bloc` (ManyToOne)
- `Bloc` a un champ `chambres` (OneToMany)

Quand vous faites `chambre.setBloc(bloc)` et `save(chambre)`, Hibernate met automatiquement à jour la relation inverse, donc le bloc contiendra automatiquement cette chambre dans sa collection `chambres`.

---

## 📝 Résumé

- ✅ **Endpoint créé** : `PUT /chambre/{id}/affecter-bloc/{blocId}`
- ✅ **Service implémenté** : `affecterChambreABloc()`
- ✅ **Gestion d'erreurs** : Exceptions si chambre ou bloc introuvable
- ✅ **DTO utilisé** : Conversion automatique avec MapStruct
- ✅ **Relation ManyToOne** : Une chambre → Un bloc → Un foyer

**La chambre est maintenant correctement affectée au bloc, et donc indirectement au foyer qui possède ce bloc !** 🎉
