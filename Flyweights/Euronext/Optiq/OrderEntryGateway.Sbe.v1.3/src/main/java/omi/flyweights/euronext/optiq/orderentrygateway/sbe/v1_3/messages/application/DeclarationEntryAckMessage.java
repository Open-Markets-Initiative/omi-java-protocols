package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.OperationType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.enums.PreMatchingType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v1_3.types.TextView;

/**
 * Represents the DeclarationEntryAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * DeclarationEntryAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeclarationEntryAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Declaration Entry Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #declarationIdOptional()} starts, from the message's start.
     */
    public static final int DECLARATION_ID_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 28;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 32;

    /**
     * Where {@link #miCofSecondaryListing()} starts, from the message's start.
     */
    public static final int MI_COF_SECONDARY_LISTING_OFFSET = 33;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 37;

    /**
     * Where {@link #preMatchingType()} starts, from the message's start.
     */
    public static final int PRE_MATCHING_TYPE_OFFSET = 38;

    /**
     * Where {@link #waiverIndicator()} starts, from the message's start.
     */
    public static final int WAIVER_INDICATOR_OFFSET = 39;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView miCofSecondaryListingView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeclarationEntryAckMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * declarationID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long declarationIdOptional() {
        return Codec.getLongLE(buffer, offset + DECLARATION_ID_OPTIONAL_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * mICofSecondaryListing
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView miCofSecondaryListing() {
        return miCofSecondaryListingView.wrap(buffer, offset + MI_COF_SECONDARY_LISTING_OFFSET);
    }

    /**
     * mICofSecondaryListing
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long miCofSecondaryListingRaw() {
        return (Codec.getIntBE(buffer, offset + MI_COF_SECONDARY_LISTING_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * operationType
     *
     * @return the value, or null when the protocol declares none for {@link #operationTypeRaw()}
     */
    public OperationType operationType() {
        return OperationType.get(operationTypeRaw());
    }

    /**
     * operationType
     *
     * @return the value as it was sent
     */
    public short operationTypeRaw() {
        return (short) (buffer.getByte(offset + OPERATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * preMatchingType
     *
     * @return the value, or null when the protocol declares none for {@link #preMatchingTypeRaw()}
     */
    public PreMatchingType preMatchingType() {
        return PreMatchingType.get(preMatchingTypeRaw());
    }

    /**
     * preMatchingType
     *
     * @return the value as it was sent
     */
    public short preMatchingTypeRaw() {
        return (short) (buffer.getByte(offset + PRE_MATCHING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * WaiverIndicator_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte waiverIndicator() {
        return buffer.getByte(offset + WAIVER_INDICATOR_OFFSET);
    }

    /**
     * LRGS
     *
     * @return bit 0 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorLrgs() {
        return (waiverIndicator() & 1L) != 0L;
    }

    /**
     * RFPT
     *
     * @return bit 1 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorRfpt() {
        return ((waiverIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * NLIQ
     *
     * @return bit 2 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorNliq() {
        return ((waiverIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * OILQ
     *
     * @return bit 3 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorOilq() {
        return ((waiverIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * PRIC
     *
     * @return bit 4 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorPric() {
        return ((waiverIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * SIZE
     *
     * @return bit 5 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorSize() {
        return ((waiverIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * ILQD
     *
     * @return bit 6 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorIlqd() {
        return ((waiverIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * OMF
     *
     * @return bit 7 of {@link #waiverIndicator()}
     */
    public boolean waiverIndicatorOmf() {
        return ((waiverIndicator() >>> 7) & 1L) != 0L;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", declarationIdOptional=").append(Long.toUnsignedString(declarationIdOptional()));
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", miCofSecondaryListing=").append(miCofSecondaryListing());
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        PreMatchingType preMatchingType = preMatchingType();
        if (preMatchingType == null) {
            builder.append(", preMatchingType=").append(preMatchingTypeRaw());
        }
        else {
            builder.append(", preMatchingType=").append(preMatchingType.name());
        }
        builder.append(", waiverIndicator=").append(waiverIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
