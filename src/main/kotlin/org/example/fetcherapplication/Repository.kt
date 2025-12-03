package org.example.fetcherapplication

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
@Repository
interface EmployerRepository : JpaRepository<EmployerEntity, String>
@Repository
interface VacancyRepository : JpaRepository<VacancyEntity, String>
@Repository
interface VacancyAddressRepository : JpaRepository<VacancyAddressEntity, Long>
@Repository
interface VacancyKeySkillRepository : JpaRepository<VacancyKeySkillEntity, Long>
@Repository
interface VacancySpecializationRepository : JpaRepository<VacancySpecializationEntity, Long>
@Repository
interface VacancyProfessionalRoleRepository : JpaRepository<VacancyProfessionalRoleEntity, Long>
@Repository
interface VacancyLanguageRepository : JpaRepository<VacancyLanguageEntity, Long>
@Repository
interface VacancyContactRepository : JpaRepository<VacancyContactEntity, Long>
@Repository
interface VacancyDepartmentRepository : JpaRepository<VacancyDepartmentEntity, Long>

