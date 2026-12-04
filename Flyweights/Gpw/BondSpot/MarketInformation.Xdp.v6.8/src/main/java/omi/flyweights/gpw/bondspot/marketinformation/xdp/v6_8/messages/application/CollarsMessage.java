package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.CollarType;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.types.Message;

/**
 * Represents the CollarsMessage message from the MarketInformation protocol.
 *
 * <p>
 * A Collars message informs Clients of modifications in authorized price fluctuations for an instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CollarsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Collars Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 8;

    /**
     * Where {@link #highCollar()} starts, from the message's start.
     */
    public static final int HIGH_COLLAR_OFFSET = 12;

    /**
     * Where {@link #lowCollar()} starts, from the message's start.
     */
    public static final int LOW_COLLAR_OFFSET = 16;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 20;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 24;

    /**
     * Where {@link #highScaleCode()} starts, from the message's start.
     */
    public static final int HIGH_SCALE_CODE_OFFSET = 26;

    /**
     * Where {@link #lowScaleCode()} starts, from the message's start.
     */
    public static final int LOW_SCALE_CODE_OFFSET = 27;

    /**
     * Where {@link #collarType()} starts, from the message's start.
     */
    public static final int COLLAR_TYPE_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CollarsMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Higher bound of the collar price range (To be calculated with the HighScaleCode)
     *
     * @return the value
     */
    public long highCollar() {
        return Codec.getIntBE(buffer, offset + HIGH_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lower bound of the collar price range (To be calculated with the LowScaleCode)
     *
     * @return the value
     */
    public long lowCollar() {
        return Codec.getIntBE(buffer, offset + LOW_COLLAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * To be combined with HighCollar
     *
     * @return the value
     */
    public short highScaleCode() {
        return (short) (buffer.getByte(offset + HIGH_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with LowCollar
     *
     * @return the value
     */
    public short lowScaleCode() {
        return (short) (buffer.getByte(offset + LOW_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Defines the type of collars
     *
     * @return the value, or null when the protocol declares none for {@link #collarTypeRaw()}
     */
    public CollarType collarType() {
        return CollarType.get(collarTypeRaw());
    }

    /**
     * Defines the type of collars
     *
     * @return the value as it was sent
     */
    public char collarTypeRaw() {
        return (char) (buffer.getByte(offset + COLLAR_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", highCollar=").append(highCollar());
        builder.append(", lowCollar=").append(lowCollar());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", highScaleCode=").append(highScaleCode());
        builder.append(", lowScaleCode=").append(lowScaleCode());
        CollarType collarType = collarType();
        if (collarType == null) {
            builder.append(", collarType=").append(collarTypeRaw());
        }
        else {
            builder.append(", collarType=").append(collarType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
