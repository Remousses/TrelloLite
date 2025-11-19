package com.remousses.trello_lite.component;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ModelMapperCustomize extends ModelMapper {

    public ModelMapperCustomize() {
        super();
//                .setSkipNullEnabled(true)
//                .setAmbiguityIgnored(true)
//                .setPropertyCondition(ctx ->
//                        !(ctx.getSource() instanceof PersistentCollection<?>));
//        Converter<PersistentSet, Set> persistentSetConverter = new Converter<>() {
//            @Override
//            public Set convert(MappingContext<PersistentSet, Set> ctx) {
//                PersistentSet source = ctx.getSource();
//                if (source == null) return null;
//
//                // Copie 100% stable
//                // Le snapshot est IMMOBILE → pas de ConcurrentModificationException
//                Collection<?> snapshot = source.getStoredSnapshot() instanceof Collection
//                        ? (Collection<?>) source.getStoredSnapshot()
//                        : source;
//
//                return new HashSet<>(snapshot);
//            }
//        };
//
//        // Ajout automatique du converter custom
//        this.addConverter(persistentSetConverter);

        // Configuration complémentaire
        this.getConfiguration()
                .setCollectionsMergeEnabled(false)
                .setSkipNullEnabled(true);
    }

    public <S, T> List<T> map(List<S> source, Class<T> targetClass) {
        List<S> copy = List.copyOf(source);
        return copy
                .stream()
                .map(element -> this.map(element, targetClass))
                .toList();
    }

    public <S, T> Set<T> map(Set<S> source, Class<T> targetClass) {
        Set<S> copy = Set.copyOf(source);
        return copy
                .stream()
                .map(element -> this.map(element, targetClass))
                .collect(Collectors.toSet());
    }

//    @SuppressWarnings("unchecked")
//    public <S, T> List<T> map(List<S> source) {
//        return (List<T>) source.stream()
//                .map(this::map)
//                .toList();
//    }
//
//    @SuppressWarnings("unchecked")
//    public <S, T> Set<T> map(Set<S> source) {
//        return (Set<T>) source.stream()
//                .map(this::map)
//                .collect(Collectors.toSet());
//    }
//
//    @SuppressWarnings("unchecked")
//    public <T> T map(Object source) {
//        try {
//            // Déduire la classe DTO à partir de l'entité
//            String dtoClassName = source.getClass().getCanonicalName()
//                    .replace(".entity", ".dto") + "Dto";
//            Class<T> dtoClass = (Class<T>) Class.forName(dtoClassName);
//
//            // Mapper avec ModelMapper
//            return this.map(source, dtoClass);
//
//        } catch (ClassNotFoundException e) {
//            throw new RuntimeException("DTO class not found for " + source.getClass(), e);
//        }
//    }
}