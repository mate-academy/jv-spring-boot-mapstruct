package mate.academy.mapstruct.mapper;

import java.util.List;
import mate.academy.mapstruct.config.MapperConfig;
import mate.academy.mapstruct.dto.student.CreateStudentRequestDto;
import mate.academy.mapstruct.dto.student.StudentDto;
import mate.academy.mapstruct.dto.student.StudentWithoutSubjectsDto;
import mate.academy.mapstruct.model.Student;
import mate.academy.mapstruct.model.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

@Mapper(config = MapperConfig.class)
public interface StudentMapper {
    @Mappings({
            @Mapping(source = "group.id", target = "groupId"),
            @Mapping(source = "subjects", target = "subjectIds",
                    qualifiedByName = "subjectIdsToDto"),
    })
    StudentDto toDto(Student student);

    @Mapping(source = "group.id", target = "groupId")
    StudentWithoutSubjectsDto toStudentWithoutSubjectsDto(Student student);

    @Mappings({
            @Mapping(source = "groupId", target = "group.id"),
            @Mapping(source = "subjects", target = "subjects", qualifiedByName = "dtoToSubjectIds"),
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "socialSecurityNumber", ignore = true)
    })
    Student toModel(CreateStudentRequestDto requestDto);

    @Named("subjectIdsToDto")
    default List<Long> subjectIdsToDto(List<Subject> ids) {
        return ids.stream().map(Subject::getId).toList();
    }

    @Named("dtoToSubjectIds")
    default List<Subject> dtoToSubjectIds(List<Long> ids) {
        return ids.stream().map(id -> {
            Subject subject = new Subject();
            subject.setId(id);
            return subject;
        }).toList();
    }
}
