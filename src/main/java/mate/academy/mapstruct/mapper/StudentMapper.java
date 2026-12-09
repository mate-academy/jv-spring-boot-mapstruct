package mate.academy.mapstruct.mapper;

import java.util.List;
import mate.academy.mapstruct.dto.student.CreateStudentRequestDto;
import mate.academy.mapstruct.dto.student.StudentDto;
import mate.academy.mapstruct.dto.student.StudentWithoutSubjectsDto;
import mate.academy.mapstruct.model.Student;
import mate.academy.mapstruct.model.Subject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(source = "subjects", target = "subjectIds", qualifiedByName = "getSubjectIds")
    @Mapping(source = "group.id", target = "groupId")
    StudentDto toDto(Student student);

    @Named("getSubjectIds")
    default List<Long> getSubjectIds(List<Subject> subjects) {
        if (subjects == null) {
            return List.of();
        }
        return subjects.stream()
                .map(Subject::getId)
                .toList();
    }

    @Mapping(source = "group.id", target = "groupId")
    StudentWithoutSubjectsDto toStudentWithoutSubjectsDto(Student student);

    @Mapping(source = "groupId", target = "group.id")
    @Mapping(target = "id", ignore = true)
    @Mapping(source = "subjects", target = "subjects", qualifiedByName = "mapSubjects")
    Student toModel(CreateStudentRequestDto requestDto);

    @Named("mapSubjects")
    default List<Subject> mapSubjects(List<Long> subjects) {
        if (subjects == null) {
            return List.of();
        }
        return subjects.stream()
                .map(id -> {
                    Subject subject = new Subject();
                    subject.setId(id);
                    return subject;
                })
                .toList();
    }
}
