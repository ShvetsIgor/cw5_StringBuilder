package cw;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringVsStringBuilderTest {

    @Test
    void fromSnakeToCamel() {

        assertEquals("asvFghIop", StringVsStringBuilder.fromSnakeToCamel("asv_fgh_iop"));
        assertEquals("asvFghIop", StringVsStringBuilder.fromSnakeToCamel("_asv_fgh_iop"));
        assertEquals("asvFghIop", StringVsStringBuilder.fromSnakeToCamel("asv_fgh_iop_"));
        assertEquals("asvFghIop", StringVsStringBuilder.fromSnakeToCamel("asv__fgh_iop_"));
        assertEquals("asvFghIop", StringVsStringBuilder.fromSnakeToCamel("asv_ fgh_iop_"));
        assertEquals("asvFghIop", StringVsStringBuilder.fromSnakeToCamel("ASV_FGH_IOP_"));
        assertEquals("asv1Fgh1Iop", StringVsStringBuilder.fromSnakeToCamel("ASV1_FGH1_IOP_"));
        assertEquals("asv1Fgh1Iop", StringVsStringBuilder.fromSnakeToCamel("ASV_1FGH_1IOP_"));

    }
}