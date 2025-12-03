package org.example.fetcherapplication

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToOne
import jakarta.persistence.Table

@Entity
@Table(name = "employers")
data class EmployerEntity(
    @Id
    var id: String,

    var name: String,

    var url: String? = null,

    var trusted: Boolean? = null
)

@Entity
@Table(name = "vacancies")
data class VacancyEntity(
    @Id
    var id: String,

    var name: String,

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    var publishedAt: String? = null,
    var archived: Boolean? = null,
    var areaId: String? = null,
    var areaName: String? = null,
    var salaryFrom: Int? = null,
    var salaryTo: Int? = null,
    var currency: String? = null,
    var schedule: String? = null,
    var employment: String? = null,
    var experience: String? = null,

    @ManyToOne(cascade = [CascadeType.PERSIST])
    @JoinColumn(name = "employer_id")
    var employer: EmployerEntity? = null
)

@Entity
@Table(name = "vacancy_address")
data class VacancyAddressEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    var city: String?,
    var street: String?,
    var building: String?,
    var lat: Double?,
    var lng: Double?,

    @OneToOne(cascade = [CascadeType.PERSIST])
    @JoinColumn(name = "vacancy_id")
    var vacancy: VacancyEntity
)

@Entity
@Table(name = "vacancy_key_skills")
data class VacancyKeySkillEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val skillName: String,

    @ManyToOne(cascade = [CascadeType.PERSIST])
    @JoinColumn(name = "vacancy_id")
    val vacancy: VacancyEntity
)


@Entity
@Table(name = "vacancy_specializations")
data class VacancySpecializationEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val specId: String,
    val specName: String,

    @ManyToOne(cascade = [CascadeType.PERSIST])
    @JoinColumn(name = "vacancy_id")
    val vacancy: VacancyEntity
)

@Entity
@Table(name = "vacancy_professional_roles")
data class VacancyProfessionalRoleEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val roleId: String,
    val roleName: String,

    @ManyToOne(cascade = [CascadeType.PERSIST])
    @JoinColumn(name = "vacancy_id")
    val vacancy: VacancyEntity
)

@Entity
@Table(name = "vacancy_languages")
data class VacancyLanguageEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    val langId: String,
    val langName: String,
    val level: String?,

    @ManyToOne(cascade = [CascadeType.PERSIST])
    @JoinColumn(name = "vacancy_id")
    val vacancy: VacancyEntity
)

@Entity
@Table(name = "vacancy_contacts")
data class VacancyContactEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    var name: String?,
    var email: String?,
    var phone: String?,

    @OneToOne(cascade = [CascadeType.ALL], orphanRemoval = true)
    @JoinColumn(name = "vacancy_id")
    var vacancy: VacancyEntity
)

@Entity
@Table(name = "vacancy_department")
data class VacancyDepartmentEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,

    var depId: String?,
    var depName: String?,

    @OneToOne(cascade = [CascadeType.ALL], orphanRemoval = true)
    @JoinColumn(name = "vacancy_id")
    var vacancy: VacancyEntity
)






