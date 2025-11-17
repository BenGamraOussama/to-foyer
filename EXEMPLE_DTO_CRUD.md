# Exemple Complet : Utilisation des DTOs dans les Opérations CRUD

Ce document présente des exemples concrets d'utilisation des DTOs avec mapping manuel et MapStruct pour l'étude de cas Foyer.

---

## 📚 Table des Matières
1. [Exemple 1 : Création d'un Bloc (POST)](#exemple-1--création-dun-bloc-post)
2. [Exemple 2 : Lecture d'un Foyer (GET)](#exemple-2--lecture-dun-foyer-get)
3. [Exemple 3 : Mise à jour d'une Chambre (PUT)](#exemple-3--mise-à-jour-dune-chambre-put)
4. [Exemple 4 : Liste des Étudiants (GET All)](#exemple-4--liste-des-étudiants-get-all)
5. [Comparaison Mapping Manuel vs MapStruct](#comparaison-mapping-manuel-vs-mapstruct)

---

## Exemple 1 : Création d'un Bloc (POST)

### 📥 Requête HTTP
```http
POST http://localhost:8089/foyer/bloc
Content-Type: application/json

{
  "nomBloc": "Bloc A",
  "capaciteBloc": 100,
  "foyerId": 1
}
```

### 🔄 Flux de Conversion avec MapStruct

#### Étape 1 : Réception du DTO
```java
@PostMapping
public BlocDTO addBloc(@RequestBody BlocDTO blocDTO) {
    // blocDTO reçu du client :
    // {
    //   "nomBloc": "Bloc A",
    //   "capaciteBloc": 100,
    //   "foyerId": 1
    // }
```

#### Étape 2 : Conversion DTO → Entité (MapStruct)
```java
    // Conversion automatique avec MapStruct
    Bloc bloc = blocMapperMS.toEntity(blocDTO);
    
    // Résultat de la conversion :
    // Bloc {
    //   idBloc: null (sera généré par la BD),
    //   nomBloc: "Bloc A",
    //   capaciteBloc: 100,
    //   foyer: null (relation gérée par le service),
    //   chambres: null
    // }
```

#### Étape 3 : Sauvegarde en base de données
```java
    // Le service sauvegarde l'entité
    Bloc savedBloc = blocService.addOrUpdateBloc(bloc);
    
    // Après sauvegarde :
    // Bloc {
    //   idBloc: 5 (généré par la BD),
    //   nomBloc: "Bloc A",
    //   capaciteBloc: 100,
    //   foyer: Foyer{idFoyer: 1, nomFoyer: "Foyer Universitaire", ...},
    //   chambres: []
    // }
```

#### Étape 4 : Conversion Entité → DTO (MapStruct)
```java
    // Conversion pour la réponse
    return blocMapperMS.toDTO(savedBloc);
}

// DTO retourné au client :
// {
//   "idBloc": 5,
//   "nomBloc": "Bloc A",
//   "capaciteBloc": 100,
//   "foyerId": 1,
//   "foyerNom": "Foyer Universitaire",
//   "nombreChambres": 0
// }
```

### 📤 Réponse HTTP
```json
{
  "idBloc": 5,
  "nomBloc": "Bloc A",
  "capaciteBloc": 100,
  "foyerId": 1,
  "foyerNom": "Foyer Universitaire",
  "nombreChambres": 0
}
```

---

## Exemple 2 : Lecture d'un Foyer (GET)

### 📥 Requête HTTP
```http
GET http://localhost:8089/foyer/foyer/1
```

### 🔄 Flux de Conversion avec Mapping Manuel

#### Code du Contrôleur
```java
@GetMapping("/{foyer-id}")
public FoyerDTO findFoyerById(@PathVariable("foyer-id") Long idFoyer) {
    // Étape 1 : Récupération de l'entité depuis la BD
    Foyer foyer = foyerService.findFoyer(idFoyer);
    
    // Entité récupérée :
    // Foyer {
    //   idFoyer: 1,
    //   nomFoyer: "Foyer Universitaire",
    //   capaciteFoyer: 500,
    //   universite: Universite{idUniversite: 10, nomUniversite: "ESPRIT", ...},
    //   blocs: [Bloc{...}, Bloc{...}, Bloc{...}] // 3 blocs
    // }
    
    // Étape 2 : Conversion manuelle Entité → DTO
    return FoyerMapper.toDTO(foyer);
}
```

#### Implémentation du Mapper Manuel
```java
public static FoyerDTO toDTO(Foyer foyer) {
    if (foyer == null) {
        return null;
    }

    FoyerDTO dto = new FoyerDTO();
    
    // Mapping des champs simples
    dto.setIdFoyer(foyer.getIdFoyer());           // 1
    dto.setNomFoyer(foyer.getNomFoyer());         // "Foyer Universitaire"
    dto.setCapaciteFoyer(foyer.getCapaciteFoyer()); // 500

    // Mapping de la relation OneToOne avec Université
    if (foyer.getUniversite() != null) {
        dto.setUniversiteId(foyer.getUniversite().getIdUniversite());     // 10
        dto.setUniversiteNom(foyer.getUniversite().getNomUniversite());   // "ESPRIT"
    }

    // Calcul du nombre de blocs
    if (foyer.getBlocs() != null) {
        dto.setNombreBlocs(foyer.getBlocs().size());  // 3
    }

    return dto;
}
```

### 📤 Réponse HTTP
```json
{
  "idFoyer": 1,
  "nomFoyer": "Foyer Universitaire",
  "capaciteFoyer": 500,
  "universiteId": 10,
  "universiteNom": "ESPRIT",
  "nombreBlocs": 3
}
```

---

## Exemple 3 : Mise à jour d'une Chambre (PUT)

### 📥 Requête HTTP
```http
PUT http://localhost:8089/foyer/chambre
Content-Type: application/json

{
  "idChambre": 7,
  "numeroChambre": 205,
  "typeC": "DOUBLE",
  "blocId": 2
}
```

### 🔄 Flux Complet

#### Code du Contrôleur
```java
@PutMapping
public ChambreDTO updateChambre(@RequestBody ChambreDTO chambreDTO) {
    // DTO reçu :
    // {
    //   "idChambre": 7,
    //   "numeroChambre": 205,
    //   "typeC": "DOUBLE",
    //   "blocId": 2
    // }
    
    // Étape 1 : Conversion DTO → Entité avec MapStruct
    Chambre chambre = chambreMapperMS.toEntity(chambreDTO);
    
    // Chambre après conversion :
    // Chambre {
    //   idChambre: 7,
    //   numeroChambre: 205,
    //   typeC: TypeChambre.DOUBLE,
    //   bloc: null (géré par le service),
    //   reservations: null
    // }
    
    // Étape 2 : Mise à jour en BD
    Chambre updatedChambre = chambreService.addOrUpdateChambre(chambre);
    
    // Chambre après mise à jour :
    // Chambre {
    //   idChambre: 7,
    //   numeroChambre: 205,
    //   typeC: TypeChambre.DOUBLE,
    //   bloc: Bloc{idBloc: 2, nomBloc: "Bloc B", ...},
    //   reservations: [Reservation{...}, Reservation{...}] // 2 réservations
    // }
    
    // Étape 3 : Conversion Entité → DTO
    return chambreMapperMS.toDTO(updatedChambre);
}
```

#### Code MapStruct Généré (simplifié)
```java
// Classe générée automatiquement : ChambreMapperMSImpl
@Override
public ChambreDTO toDTO(Chambre chambre) {
    if (chambre == null) {
        return null;
    }

    ChambreDTO chambreDTO = new ChambreDTO();

    // Mapping automatique des champs
    chambreDTO.setIdChambre(chambre.getIdChambre());
    chambreDTO.setNumeroChambre(chambre.getNumeroChambre());
    chambreDTO.setTypeC(chambre.getTypeC());
    
    // Mapping de la relation avec Bloc
    if (chambre.getBloc() != null) {
        chambreDTO.setBlocId(chambre.getBloc().getIdBloc());
        chambreDTO.setBlocNom(chambre.getBloc().getNomBloc());
    }
    
    // Expression Java pour calculer le nombre de réservations
    chambreDTO.setNombreReservations(
        chambre.getReservations() != null ? chambre.getReservations().size() : null
    );

    return chambreDTO;
}
```

### 📤 Réponse HTTP
```json
{
  "idChambre": 7,
  "numeroChambre": 205,
  "typeC": "DOUBLE",
  "blocId": 2,
  "blocNom": "Bloc B",
  "nombreReservations": 2
}
```

---

## Exemple 4 : Liste des Étudiants (GET All)

### 📥 Requête HTTP
```http
GET http://localhost:8089/foyer/etudiant
```

### 🔄 Flux de Conversion de Liste

#### Code du Contrôleur
```java
@GetMapping
public List<EtudiantDTO> getEtudiants() {
    // Étape 1 : Récupération de toutes les entités
    List<Etudiant> etudiants = etudiantService.findAllEtudiants();
    
    // Liste d'entités :
    // [
    //   Etudiant { idEtudiant: 1, nomEt: "Dupont", prenomEt: "Jean", ... },
    //   Etudiant { idEtudiant: 2, nomEt: "Martin", prenomEt: "Marie", ... },
    //   Etudiant { idEtudiant: 3, nomEt: "Durand", prenomEt: "Paul", ... }
    // ]
    
    // Étape 2 : Conversion de la liste avec MapStruct
    return etudiantMapperMS.toDTOList(etudiants);
}
```

#### Implémentation MapStruct
```java
// Interface MapStruct
@Mapper(componentModel = "spring")
public interface EtudiantMapperMS {
    
    // Mapping unitaire
    @Mapping(target = "nombreReservations", 
             expression = "java(etudiant.getReservations() != null ? etudiant.getReservations().size() : null)")
    EtudiantDTO toDTO(Etudiant etudiant);
    
    // Mapping de liste (génération automatique)
    List<EtudiantDTO> toDTOList(List<Etudiant> etudiants);
}
```

#### Code Généré par MapStruct
```java
@Override
public List<EtudiantDTO> toDTOList(List<Etudiant> etudiants) {
    if (etudiants == null) {
        return null;
    }

    List<EtudiantDTO> list = new ArrayList<>(etudiants.size());
    
    // Conversion de chaque élément
    for (Etudiant etudiant : etudiants) {
        list.add(toDTO(etudiant));
    }

    return list;
}
```

### 📤 Réponse HTTP
```json
[
  {
    "idEtudiant": 1,
    "nomEt": "Dupont",
    "prenomEt": "Jean",
    "cin": 12345678,
    "ecole": "ESPRIT",
    "dateNaissance": "2000-01-15",
    "nombreReservations": 1
  },
  {
    "idEtudiant": 2,
    "nomEt": "Martin",
    "prenomEt": "Marie",
    "cin": 87654321,
    "ecole": "ESPRIT",
    "dateNaissance": "2001-03-22",
    "nombreReservations": 2
  },
  {
    "idEtudiant": 3,
    "nomEt": "Durand",
    "prenomEt": "Paul",
    "cin": 11223344,
    "ecole": "INSAT",
    "dateNaissance": "1999-12-05",
    "nombreReservations": 0
  }
]
```

---

## Comparaison Mapping Manuel vs MapStruct

### ✋ Mapping Manuel (BlocMapper)

**Avantages :**
- ✅ Contrôle total sur la logique de conversion
- ✅ Facile à déboguer
- ✅ Pas de dépendance externe
- ✅ Compréhensible immédiatement

**Inconvénients :**
- ❌ Code verbeux et répétitif
- ❌ Maintenance manuelle requise
- ❌ Risque d'oubli de champs

**Exemple :**
```java
public static BlocDTO toDTO(Bloc bloc) {
    if (bloc == null) {
        return null;
    }

    BlocDTO dto = new BlocDTO();
    dto.setIdBloc(bloc.getIdBloc());
    dto.setNomBloc(bloc.getNomBloc());
    dto.setCapaciteBloc(bloc.getCapaciteBloc());

    if (bloc.getFoyer() != null) {
        dto.setFoyerId(bloc.getFoyer().getIdFoyer());
        dto.setFoyerNom(bloc.getFoyer().getNomFoyer());
    }

    if (bloc.getChambres() != null) {
        dto.setNombreChambres(bloc.getChambres().size());
    }

    return dto;
}
```

### 🤖 MapStruct (BlocMapperMS)

**Avantages :**
- ✅ Code concis et lisible
- ✅ Génération automatique à la compilation
- ✅ Performance optimale (pas de réflexion)
- ✅ Type-safe
- ✅ Maintenance réduite

**Inconvénients :**
- ❌ Courbe d'apprentissage
- ❌ Nécessite une configuration Maven/Gradle
- ❌ Débogage plus complexe (code généré)

**Exemple :**
```java
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BlocMapperMS {
    
    @Mapping(source = "foyer.idFoyer", target = "foyerId")
    @Mapping(source = "foyer.nomFoyer", target = "foyerNom")
    @Mapping(target = "nombreChambres", expression = "java(bloc.getChambres() != null ? bloc.getChambres().size() : null)")
    BlocDTO toDTO(Bloc bloc);
    
    @Mapping(target = "foyer", ignore = true)
    @Mapping(target = "chambres", ignore = true)
    Bloc toEntity(BlocDTO dto);
    
    List<BlocDTO> toDTOList(List<Bloc> blocs);
}
```

### 📊 Tableau Comparatif

| Critère | Mapping Manuel | MapStruct |
|---------|---------------|-----------|
| **Lignes de code** | ~30 lignes | ~10 lignes |
| **Performance** | ⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| **Maintenabilité** | ⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| **Facilité de débogage** | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ |
| **Type Safety** | ⭐⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| **Configuration** | Aucune | Maven/Gradle |

---

## 🎯 Bonnes Pratiques

### 1. **Toujours valider les DTOs**
```java
@PostMapping
public BlocDTO addBloc(@Valid @RequestBody BlocDTO blocDTO) {
    // @Valid déclenche la validation Bean Validation
    ...
}
```

### 2. **Gérer les relations dans le Service**
```java
// ❌ Mauvais : Relations dans le mapper
Bloc bloc = blocMapper.toEntity(blocDTO);
bloc.setFoyer(foyerRepository.findById(blocDTO.getFoyerId()).orElse(null));

// ✅ Bon : Relations dans le service
@Service
public class BlocServiceImpl {
    public Bloc addOrUpdateBloc(Bloc bloc, Long foyerId) {
        if (foyerId != null) {
            Foyer foyer = foyerRepository.findById(foyerId)
                .orElseThrow(() -> new EntityNotFoundException("Foyer not found"));
            bloc.setFoyer(foyer);
        }
        return blocRepository.save(bloc);
    }
}
```

### 3. **Utiliser des DTOs différents pour Input/Output**
```java
// Pour la création (sans ID)
public class CreateBlocDTO {
    String nomBloc;
    Long capaciteBloc;
    Long foyerId;
}

// Pour la réponse (avec toutes les infos)
public class BlocDTO {
    Long idBloc;
    String nomBloc;
    Long capaciteBloc;
    Long foyerId;
    String foyerNom;
    Integer nombreChambres;
}
```

---

## 🚀 Pour Aller Plus Loin

### Test Unitaire d'un Mapper
```java
@Test
void testBlocToDTO() {
    // Arrange
    Bloc bloc = new Bloc();
    bloc.setIdBloc(1L);
    bloc.setNomBloc("Bloc A");
    bloc.setCapaciteBloc(100L);
    
    Foyer foyer = new Foyer();
    foyer.setIdFoyer(5L);
    foyer.setNomFoyer("Foyer Test");
    bloc.setFoyer(foyer);
    
    // Act
    BlocDTO dto = BlocMapper.toDTO(bloc);
    
    // Assert
    assertNotNull(dto);
    assertEquals(1L, dto.getIdBloc());
    assertEquals("Bloc A", dto.getNomBloc());
    assertEquals(100L, dto.getCapaciteBloc());
    assertEquals(5L, dto.getFoyerId());
    assertEquals("Foyer Test", dto.getFoyerNom());
}
```

---

## 📝 Conclusion

Les DTOs avec mapping (manuel ou MapStruct) permettent de :
- ✅ Séparer la couche API de la couche métier
- ✅ Éviter les problèmes de sérialisation JSON (lazy loading, cycles)
- ✅ Contrôler exactement les données exposées
- ✅ Améliorer les performances (moins de données transférées)
- ✅ Faciliter l'évolution de l'API (versioning)

**Recommandation :** Utilisez **MapStruct** pour les projets de production, et le **mapping manuel** pour l'apprentissage ou les cas très spécifiques.
