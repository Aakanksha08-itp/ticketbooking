package com.movie.booking.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PagedData<T> {

    /** The records on this page. Never null; may be empty. */
    private List<T> content;

    /** Zero-based index of the current page. */
    private int page;

    /** Maximum number of records per page as requested by the client. */
    private int size;

    /** Total record count across all pages, regardless of current page. */
    private long totalElements;

    /** Total number of pages: {@code ceil(totalElements / size)}. */
    private int totalPages;

    /** {@code true} when a next page exists (i.e. {@code page < totalPages - 1}). */
    private boolean hasNext;

    /** {@code true} when a previous page exists (i.e. {@code page > 0}). */
    private boolean hasPrevious;

    /**
     * Builds a {@link PagedData} from a Spring Data {@link Page}, copying
     * all pagination metadata and the content list.
     *
     * <p>The element type {@code T} must already be the DTO type — map the
     * Spring page before calling this method if needed:
     * <pre>{@code
     * Page<MovieDto> dtoPage = entityPage.map(movieMapper::toDto);
     * PagedData<MovieDto> paged = PagedData.from(dtoPage);
     * }</pre>
     *
     * @param springPage Spring Data page result
     * @param <T>        element type
     * @return fully populated {@link PagedData}
     */
    public static <T> PagedData<T> from(Page<T> springPage) {
        return PagedData.<T>builder()
                .content(springPage.getContent())
                .page(springPage.getNumber())
                .size(springPage.getSize())
                .totalElements(springPage.getTotalElements())
                .totalPages(springPage.getTotalPages())
                .hasNext(springPage.hasNext())
                .hasPrevious(springPage.hasPrevious())
                .build();
    }
}
