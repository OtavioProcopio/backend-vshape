package bit3.union.vshape.shared.response;

import java.time.LocalDateTime;

public record ErrorResponseDTO(
    int codigo,
    String mensagem,
    LocalDateTime timestamp,
    String caminho
) {}
