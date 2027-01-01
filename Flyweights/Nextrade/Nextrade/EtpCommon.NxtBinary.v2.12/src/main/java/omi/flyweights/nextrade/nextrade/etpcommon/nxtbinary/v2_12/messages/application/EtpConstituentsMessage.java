package omi.flyweights.nextrade.nextrade.etpcommon.nxtbinary.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.TextView;

/**
 * Represents the EtpConstituentsMessage message from the EtpCommon protocol.
 *
 * <p>
 * Constituents of Structured Products.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtpConstituentsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etp Constituents Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 203;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #indexCalculationInstitutionTypeCode()} starts, from the message's start.
     */
    public static final int INDEX_CALCULATION_INSTITUTION_TYPE_CODE_OFFSET = 4;

    /**
     * Where {@link #indexMarketClassificationId()} starts, from the message's start.
     */
    public static final int INDEX_MARKET_CLASSIFICATION_ID_OFFSET = 6;

    /**
     * Where {@link #indexSequenceNumber()} starts, from the message's start.
     */
    public static final int INDEX_SEQUENCE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #indexLeverageInverseTypeCode()} starts, from the message's start.
     */
    public static final int INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET = 15;

    /**
     * Where {@link #indexName()} starts, from the message's start.
     */
    public static final int INDEX_NAME_OFFSET = 17;

    /**
     * Where {@link #indexNameInEn()} starts, from the message's start.
     */
    public static final int INDEX_NAME_IN_EN_OFFSET = 97;

    /**
     * Where {@link #indexAssetClassificationId1()} starts, from the message's start.
     */
    public static final int INDEX_ASSET_CLASSIFICATION_ID_1_OFFSET = 177;

    /**
     * Where {@link #indexAssetClassificationId2()} starts, from the message's start.
     */
    public static final int INDEX_ASSET_CLASSIFICATION_ID_2_OFFSET = 183;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 189;

    /**
     * Where {@link #filler()} starts, from the message's start.
     */
    public static final int FILLER_OFFSET = 195;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 199;

    private final TextView indexCalculationInstitutionTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView indexMarketClassificationIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView indexSequenceNumberView = new TextView(3, (byte) ' ', false, true);

    private final TextView indexLeverageInverseTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView indexNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView indexNameInEnView = new TextView(80, (byte) ' ', false, true);

    private final TextView indexAssetClassificationId1View = new TextView(6, (byte) ' ', false, true);

    private final TextView indexAssetClassificationId2View = new TextView(6, (byte) ' ', false, true);

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView fillerView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtpConstituentsMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the value
     */
    public int messageSequenceNumber() {
        return Codec.getIntLE(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Index Calculation Institution_Type Code 01: KRX 02: FnGuide 03: SP 04: KIS Pricing 05: MSCI 06: CSI 07: Korean Asset Pricing(KAP) 08: WiseFn 09: HangSeng 10: TSE(Tokyo Stock Exchange) 11: Markit 12: S.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexCalculationInstitutionTypeCode() {
        return indexCalculationInstitutionTypeCodeView.wrap(buffer, offset + INDEX_CALCULATION_INSTITUTION_TYPE_CODE_OFFSET);
    }

    /**
     * Index Calculation Institution_Type Code 01: KRX 02: FnGuide 03: SP 04: KIS Pricing 05: MSCI 06: CSI 07: Korean Asset Pricing(KAP) 08: WiseFn 09: HangSeng 10: TSE(Tokyo Stock Exchange) 11: Markit 12: S.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexCalculationInstitutionTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + INDEX_CALCULATION_INSTITUTION_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexMarketClassificationId() {
        return indexMarketClassificationIdView.wrap(buffer, offset + INDEX_MARKET_CLASSIFICATION_ID_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexMarketClassificationIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_MARKET_CLASSIFICATION_ID_OFFSET);
    }

    /**
     * Index Sequence Number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexSequenceNumber() {
        return indexSequenceNumberView.wrap(buffer, offset + INDEX_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Index Sequence Number.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexSequenceNumberRaw() {
        return Codec.getUnsigned3BE(buffer, offset + INDEX_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Index Leverage/Inverse_Type Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexLeverageInverseTypeCode() {
        return indexLeverageInverseTypeCodeView.wrap(buffer, offset + INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET);
    }

    /**
     * Index Leverage/Inverse_Type Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexLeverageInverseTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + INDEX_LEVERAGE_INVERSE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Index Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexName() {
        return indexNameView.wrap(buffer, offset + INDEX_NAME_OFFSET);
    }

    /**
     * Index Name in EN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexNameInEn() {
        return indexNameInEnView.wrap(buffer, offset + INDEX_NAME_IN_EN_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexAssetClassificationId1() {
        return indexAssetClassificationId1View.wrap(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_1_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexAssetClassificationId1Raw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_1_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexAssetClassificationId2() {
        return indexAssetClassificationId2View.wrap(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_2_OFFSET);
    }

    /**
     * *Level 1_classification(2 digits) + Level 2_classification(2 digits) + Level 3 classification(2 digits). - '00' is marked in case the value(s) of each classification is(are) omitted. However, the valu.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexAssetClassificationId2Raw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ASSET_CLASSIFICATION_ID_2_OFFSET);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView filler() {
        return fillerView.wrap(buffer, offset + FILLER_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerRaw() {
        return (Codec.getIntBE(buffer, offset + FILLER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the value
     */
    public int endKeyword() {
        return Codec.getIntLE(buffer, offset + END_KEYWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=").append(messageSequenceNumber());
        builder.append(", indexCalculationInstitutionTypeCode=").append(indexCalculationInstitutionTypeCode());
        builder.append(", indexMarketClassificationId=").append(indexMarketClassificationId());
        builder.append(", indexSequenceNumber=").append(indexSequenceNumber());
        builder.append(", indexLeverageInverseTypeCode=").append(indexLeverageInverseTypeCode());
        builder.append(", indexName=").append(indexName());
        builder.append(", indexNameInEn=").append(indexNameInEn());
        builder.append(", indexAssetClassificationId1=").append(indexAssetClassificationId1());
        builder.append(", indexAssetClassificationId2=").append(indexAssetClassificationId2());
        builder.append(", indexId=").append(indexId());
        builder.append(", filler=").append(filler());
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
