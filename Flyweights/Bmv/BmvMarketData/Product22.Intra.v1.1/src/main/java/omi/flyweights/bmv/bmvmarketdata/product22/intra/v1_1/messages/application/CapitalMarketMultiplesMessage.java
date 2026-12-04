package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums.MultipleType;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.Message;

/**
 * Represents the CapitalMarketMultiplesMessage message from the Product22 protocol.
 *
 * <p>
 * Capital Market Multiples
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CapitalMarketMultiplesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Capital Market Multiples Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 130;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #multipleType()} starts, from the message's start.
     */
    public static final int MULTIPLE_TYPE_OFFSET = 4;

    /**
     * Where {@link #registryNumber()} starts, from the message's start.
     */
    public static final int REGISTRY_NUMBER_OFFSET = 5;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 6;

    /**
     * Where {@link #subsector()} starts, from the message's start.
     */
    public static final int SUBSECTOR_OFFSET = 7;

    /**
     * Where {@link #businessLine()} starts, from the message's start.
     */
    public static final int BUSINESS_LINE_OFFSET = 8;

    /**
     * Where {@link #subLine()} starts, from the message's start.
     */
    public static final int SUB_LINE_OFFSET = 9;

    /**
     * Where {@link #pflepaMultiple()} starts, from the message's start.
     */
    public static final int PFLEPA_MULTIPLE_OFFSET = 10;

    /**
     * The decimal places of {@link #pflepaMultiple()}: its raw integer is the value times ten to this power.
     */
    public static final int PFLEPA_MULTIPLE_DECIMALS = 8;

    /**
     * Where {@link #pfepaMultiple()} starts, from the message's start.
     */
    public static final int PFEPA_MULTIPLE_OFFSET = 18;

    /**
     * The decimal places of {@link #pfepaMultiple()}: its raw integer is the value times ten to this power.
     */
    public static final int PFEPA_MULTIPLE_DECIMALS = 8;

    /**
     * Where {@link #veUaiidaMultiple()} starts, from the message's start.
     */
    public static final int VE_UAIIDA_MULTIPLE_OFFSET = 26;

    /**
     * The decimal places of {@link #veUaiidaMultiple()}: its raw integer is the value times ten to this power.
     */
    public static final int VE_UAIIDA_MULTIPLE_DECIMALS = 8;

    /**
     * Where {@link #pU()} starts, from the message's start.
     */
    public static final int PU_OFFSET = 34;

    /**
     * The decimal places of {@link #pU()}: its raw integer is the value times ten to this power.
     */
    public static final int PU_DECIMALS = 8;

    /**
     * Where {@link #pVl()} starts, from the message's start.
     */
    public static final int P_VL_OFFSET = 42;

    /**
     * The decimal places of {@link #pVl()}: its raw integer is the value times ten to this power.
     */
    public static final int P_VL_DECIMALS = 8;

    /**
     * Where {@link #f1PUnoc()} starts, from the message's start.
     */
    public static final int F1P_UNOC_OFFSET = 50;

    /**
     * The decimal places of {@link #f1PUnoc()}: its raw integer is the value times ten to this power.
     */
    public static final int F1P_UNOC_DECIMALS = 8;

    /**
     * Where {@link #f2PUnoc()} starts, from the message's start.
     */
    public static final int F2P_UNOC_OFFSET = 58;

    /**
     * The decimal places of {@link #f2PUnoc()}: its raw integer is the value times ten to this power.
     */
    public static final int F2P_UNOC_DECIMALS = 8;

    /**
     * Where {@link #f1PUe()} starts, from the message's start.
     */
    public static final int F1P_UE_OFFSET = 66;

    /**
     * The decimal places of {@link #f1PUe()}: its raw integer is the value times ten to this power.
     */
    public static final int F1P_UE_DECIMALS = 8;

    /**
     * Where {@link #f2PUe()} starts, from the message's start.
     */
    public static final int F2P_UE_OFFSET = 74;

    /**
     * The decimal places of {@link #f2PUe()}: its raw integer is the value times ten to this power.
     */
    public static final int F2P_UE_DECIMALS = 8;

    /**
     * Where {@link #f1VeUaiida()} starts, from the message's start.
     */
    public static final int F1_VE_UAIIDA_OFFSET = 82;

    /**
     * The decimal places of {@link #f1VeUaiida()}: its raw integer is the value times ten to this power.
     */
    public static final int F1_VE_UAIIDA_DECIMALS = 8;

    /**
     * Where {@link #f2VeUaiida()} starts, from the message's start.
     */
    public static final int F2_VE_UAIIDA_OFFSET = 90;

    /**
     * The decimal places of {@link #f2VeUaiida()}: its raw integer is the value times ten to this power.
     */
    public static final int F2_VE_UAIIDA_DECIMALS = 8;

    /**
     * Where {@link #f1PU()} starts, from the message's start.
     */
    public static final int F1PU_OFFSET = 98;

    /**
     * The decimal places of {@link #f1PU()}: its raw integer is the value times ten to this power.
     */
    public static final int F1PU_DECIMALS = 8;

    /**
     * Where {@link #f2PU()} starts, from the message's start.
     */
    public static final int F2PU_OFFSET = 106;

    /**
     * The decimal places of {@link #f2PU()}: its raw integer is the value times ten to this power.
     */
    public static final int F2PU_DECIMALS = 8;

    /**
     * Where {@link #f1PVl()} starts, from the message's start.
     */
    public static final int F1P_VL_OFFSET = 114;

    /**
     * The decimal places of {@link #f1PVl()}: its raw integer is the value times ten to this power.
     */
    public static final int F1P_VL_DECIMALS = 8;

    /**
     * Where {@link #f2PVl()} starts, from the message's start.
     */
    public static final int F2P_VL_OFFSET = 122;

    /**
     * The decimal places of {@link #f2PVl()}: its raw integer is the value times ten to this power.
     */
    public static final int F2P_VL_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CapitalMarketMultiplesMessage() {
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
     * Unique code during instruments life For the sector multiples a null is sent (represented by the maximum possible value for this type of value, in this case it is 2,147,483,647)
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * "E"=Multiple of market by transmitter, "S"=Multiple of market by sector
     *
     * @return the value, or null when the protocol declares none for {@link #multipleTypeRaw()}
     */
    public MultipleType multipleType() {
        return MultipleType.get(multipleTypeRaw());
    }

    /**
     * "E"=Multiple of market by transmitter, "S"=Multiple of market by sector
     *
     * @return the value as it was sent
     */
    public char multipleTypeRaw() {
        return (char) (buffer.getByte(offset + MULTIPLE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Registries sent number
     *
     * @return the character
     */
    public char registryNumber() {
        return (char) (buffer.getByte(offset + REGISTRY_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Sector
     *
     * @return the value
     */
    public byte sector() {
        return buffer.getByte(offset + SECTOR_OFFSET);
    }

    /**
     * Subsector
     *
     * @return the value
     */
    public byte subsector() {
        return buffer.getByte(offset + SUBSECTOR_OFFSET);
    }

    /**
     * Business Line
     *
     * @return the value
     */
    public byte businessLine() {
        return buffer.getByte(offset + BUSINESS_LINE_OFFSET);
    }

    /**
     * Sub-Line
     *
     * @return the value
     */
    public byte subLine() {
        return buffer.getByte(offset + SUB_LINE_OFFSET);
    }

    /**
     * P/FLEPA Multiple
     *
     * @return the raw integer, the value times ten to the power of PFLEPA_MULTIPLE_DECIMALS
     */
    public long pflepaMultiple() {
        return Codec.getLongBE(buffer, offset + PFLEPA_MULTIPLE_OFFSET);
    }

    /**
     * P/FEPA Multiple
     *
     * @return the raw integer, the value times ten to the power of PFEPA_MULTIPLE_DECIMALS
     */
    public long pfepaMultiple() {
        return Codec.getLongBE(buffer, offset + PFEPA_MULTIPLE_OFFSET);
    }

    /**
     * VE-UAIIDA Multiple
     *
     * @return the raw integer, the value times ten to the power of VE_UAIIDA_MULTIPLE_DECIMALS
     */
    public long veUaiidaMultiple() {
        return Codec.getLongBE(buffer, offset + VE_UAIIDA_MULTIPLE_OFFSET);
    }

    /**
     * P U
     *
     * @return the raw integer, the value times ten to the power of PU_DECIMALS
     */
    public long pU() {
        return Codec.getLongBE(buffer, offset + PU_OFFSET);
    }

    /**
     * P VL
     *
     * @return the raw integer, the value times ten to the power of P_VL_DECIMALS
     */
    public long pVl() {
        return Codec.getLongBE(buffer, offset + P_VL_OFFSET);
    }

    /**
     * F1_P_UNOC
     *
     * @return the raw integer, the value times ten to the power of F1P_UNOC_DECIMALS
     */
    public long f1PUnoc() {
        return Codec.getLongBE(buffer, offset + F1P_UNOC_OFFSET);
    }

    /**
     * F2_P_UNOC
     *
     * @return the raw integer, the value times ten to the power of F2P_UNOC_DECIMALS
     */
    public long f2PUnoc() {
        return Codec.getLongBE(buffer, offset + F2P_UNOC_OFFSET);
    }

    /**
     * F1_P_UE
     *
     * @return the raw integer, the value times ten to the power of F1P_UE_DECIMALS
     */
    public long f1PUe() {
        return Codec.getLongBE(buffer, offset + F1P_UE_OFFSET);
    }

    /**
     * F2_P_UE
     *
     * @return the raw integer, the value times ten to the power of F2P_UE_DECIMALS
     */
    public long f2PUe() {
        return Codec.getLongBE(buffer, offset + F2P_UE_OFFSET);
    }

    /**
     * F1_VE_UAIIDA
     *
     * @return the raw integer, the value times ten to the power of F1_VE_UAIIDA_DECIMALS
     */
    public long f1VeUaiida() {
        return Codec.getLongBE(buffer, offset + F1_VE_UAIIDA_OFFSET);
    }

    /**
     * F2_VE_UAIIDA
     *
     * @return the raw integer, the value times ten to the power of F2_VE_UAIIDA_DECIMALS
     */
    public long f2VeUaiida() {
        return Codec.getLongBE(buffer, offset + F2_VE_UAIIDA_OFFSET);
    }

    /**
     * F1_P_U
     *
     * @return the raw integer, the value times ten to the power of F1PU_DECIMALS
     */
    public long f1PU() {
        return Codec.getLongBE(buffer, offset + F1PU_OFFSET);
    }

    /**
     * F2_P_U
     *
     * @return the raw integer, the value times ten to the power of F2PU_DECIMALS
     */
    public long f2PU() {
        return Codec.getLongBE(buffer, offset + F2PU_OFFSET);
    }

    /**
     * F1_P_VL
     *
     * @return the raw integer, the value times ten to the power of F1P_VL_DECIMALS
     */
    public long f1PVl() {
        return Codec.getLongBE(buffer, offset + F1P_VL_OFFSET);
    }

    /**
     * F2_P_VL
     *
     * @return the raw integer, the value times ten to the power of F2P_VL_DECIMALS
     */
    public long f2PVl() {
        return Codec.getLongBE(buffer, offset + F2P_VL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        MultipleType multipleType = multipleType();
        if (multipleType == null) {
            builder.append(", multipleType=").append(multipleTypeRaw());
        }
        else {
            builder.append(", multipleType=").append(multipleType.name());
        }
        builder.append(", registryNumber=").append(registryNumber());
        builder.append(", sector=").append(sector());
        builder.append(", subsector=").append(subsector());
        builder.append(", businessLine=").append(businessLine());
        builder.append(", subLine=").append(subLine());
        builder.append(", pflepaMultiple=").append(pflepaMultiple());
        builder.append(", pfepaMultiple=").append(pfepaMultiple());
        builder.append(", veUaiidaMultiple=").append(veUaiidaMultiple());
        builder.append(", pU=").append(pU());
        builder.append(", pVl=").append(pVl());
        builder.append(", f1PUnoc=").append(f1PUnoc());
        builder.append(", f2PUnoc=").append(f2PUnoc());
        builder.append(", f1PUe=").append(f1PUe());
        builder.append(", f2PUe=").append(f2PUe());
        builder.append(", f1VeUaiida=").append(f1VeUaiida());
        builder.append(", f2VeUaiida=").append(f2VeUaiida());
        builder.append(", f1PU=").append(f1PU());
        builder.append(", f2PU=").append(f2PU());
        builder.append(", f1PVl=").append(f1PVl());
        builder.append(", f2PVl=").append(f2PVl());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
