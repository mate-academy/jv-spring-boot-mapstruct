package mate.academy.mapstruct.mapper;

import java.util.Collections;
import java.util.List;
import mate.academy.mapstruct.dto.student.CreateStudentRequestDto;
import mate.academy.mapstruct.dto.student.StudentDto;
import mate.academy.mapstruct.dto.student.StudentWithoutSubjectsDto;
import mate.academy.mapstruct.model.Group;
import mate.academy.mapstruct.model.Student;
import mate.academy.mapstruct.model.Subject;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(source = "group.id", target = "groupId")
    @Mapping(target = "subjectIds", ignore = true)
    StudentDto toDto(Student student);

    @Mapping(source = "group.id", target = "groupId")
    StudentWithoutSubjectsDto toStudentWithoutSubjectsDto(Student student);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "socialSecurityNumber", ignore = true)
    @Mapping(source = "groupId", target = "group", qualifiedByName = "groupById")
    @Mapping(source = "subjects", target = "subjects", qualifiedByName = "subjectsByIds")
    Student toModel(CreateStudentRequestDto requestDto);

    @AfterMapping
    default void mapSubjectIds(@MappingTarget StudentDto dto, Student student) {
        if (student.getSubjects() != null) {
            List<Long> ids = student.getSubjects().stream()
                    .map(Subject::getId)
                    .toList();
            dto.setSubjectIds(ids);
        }
    }

    @Named("groupById")
    default Group groupById(Long id) {
        return id == null ? null : new Group(id);
    }

    @Named("subjectsByIds")
    default List<Subject> subjectsByIds(List<Long> ids) {
        if (ids == null) {
            return Collections.emptyList();
        }
        return ids.stream()
                .map(Subject::new)
                .toList();
    }

}
