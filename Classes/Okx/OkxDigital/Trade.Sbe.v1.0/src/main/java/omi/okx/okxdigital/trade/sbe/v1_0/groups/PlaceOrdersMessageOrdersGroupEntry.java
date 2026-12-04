package omi.okx.okxdigital.trade.sbe.v1_0.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.ClOrdIdField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.InstIdCodeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.OrdTypeField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.PxExponentField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.PxMantissaField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.RpiTakerAccessField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.SideField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.SzExponentField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.SzMantissaField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.TagField;
import omi.okx.okxdigital.trade.sbe.v1_0.fields.TdModeField;
import omi.okx.okxdigital.trade.sbe.v1_0.types.Field;
import omi.okx.okxdigital.trade.sbe.v1_0.types.GroupEntry;
import omi.okx.okxdigital.trade.sbe.v1_0.types.PrintOptions;

/**
 * One entry of the PlaceOrdersMessageOrdersGroup repeating group.
 *
 * <p>orders</p>
 */
public final class PlaceOrdersMessageOrdersGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 46;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "PlaceOrdersMessageOrdersGroup";

    /**
     * instIdCode
     */
    private final InstIdCodeField instIdCode = new InstIdCodeField();

    /**
     * side
     */
    private final SideField side = new SideField();

    /**
     * ordType
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * tdMode
     */
    private final TdModeField tdMode = new TdModeField();

    /**
     * szExponent
     */
    private final SzExponentField szExponent = new SzExponentField();

    /**
     * szMantissa
     */
    private final SzMantissaField szMantissa = new SzMantissaField();

    /**
     * pxExponent
     */
    private final PxExponentField pxExponent = new PxExponentField();

    /**
     * pxMantissa
     */
    private final PxMantissaField pxMantissa = new PxMantissaField();

    /**
     * clOrdId
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * tag
     */
    private final TagField tag = new TagField();

    /**
     * rpiTakerAccess
     */
    private final RpiTakerAccessField rpiTakerAccess = new RpiTakerAccessField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(instIdCode, side, ordType, tdMode, szExponent, szMantissa, pxExponent, pxMantissa, clOrdId, tag, rpiTakerAccess);

    private byte[] buffer;

    private boolean decoded;

    /**
     * instIdCode
     *
     * @return the InstIdCode field
     */
    public InstIdCodeField instIdCode() {
        return instIdCode;
    }

    /**
     * side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * ordType
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * tdMode
     *
     * @return the TdMode field
     */
    public TdModeField tdMode() {
        return tdMode;
    }

    /**
     * szExponent
     *
     * @return the SzExponent field
     */
    public SzExponentField szExponent() {
        return szExponent;
    }

    /**
     * szMantissa
     *
     * @return the SzMantissa field
     */
    public SzMantissaField szMantissa() {
        return szMantissa;
    }

    /**
     * pxExponent
     *
     * @return the PxExponent field
     */
    public PxExponentField pxExponent() {
        return pxExponent;
    }

    /**
     * pxMantissa
     *
     * @return the PxMantissa field
     */
    public PxMantissaField pxMantissa() {
        return pxMantissa;
    }

    /**
     * clOrdId
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * tag
     *
     * @return the Tag field
     */
    public TagField tag() {
        return tag;
    }

    /**
     * rpiTakerAccess
     *
     * @return the RpiTakerAccess field
     */
    public RpiTakerAccessField rpiTakerAccess() {
        return rpiTakerAccess;
    }

    private int wireBlock = ROOT_BYTE_LENGTH;

    private byte[] blockTrailer = new byte[0];

    /**
     * Sets the width the wire gives this entry's fixed part, as the list holding it states.
     *
     * @param wireBlock the width in bytes
     */
    public void wireBlock(int wireBlock) {
        this.wireBlock = wireBlock;
    }

    /**
     * Returns the bytes of this entry's known fields that lie wholly inside its block.
     *
     * @return the width in bytes; a field past it is absent
     */
    public int knownBytes() {
        if (wireBlock >= 46) {
            return 46;
        }
        if (wireBlock >= 45) {
            return 45;
        }
        if (wireBlock >= 37) {
            return 37;
        }
        if (wireBlock >= 29) {
            return 29;
        }
        if (wireBlock >= 21) {
            return 21;
        }
        if (wireBlock >= 20) {
            return 20;
        }
        if (wireBlock >= 12) {
            return 12;
        }
        if (wireBlock >= 11) {
            return 11;
        }
        if (wireBlock >= 10) {
            return 10;
        }
        if (wireBlock >= 9) {
            return 9;
        }
        if (wireBlock >= 8) {
            return 8;
        }
        return 0;
    }

    /**
     * Returns what this entry's block held past the fields this class knows.
     *
     * @return a copy of those bytes, empty when the block held no more
     */
    public byte[] blockTrailer() {
        return blockTrailer.clone();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        return parseBlock(data, offset, end, ROOT_BYTE_LENGTH);
    }

    /**
     * Decodes this entry given the width the wire states for its fixed part.
     *
     * @param data   the buffer to decode from
     * @param offset the index of this entry's first byte
     * @param end    the index just past the last byte this entry may read
     * @param block  the width of the fixed part
     * @return true when every field inside the block, and what follows it, decoded
     */
    public boolean parseBlock(byte[] data, int offset, int end, int block) {
        clear();
        this.wireBlock = block;
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock) {
            return false;
        }

        int cursor = offset;
        int known = knownBytes();
        if (known >= 8) {
            if (!instIdCode.parse(data, cursor)) {
                return false;
            }
            cursor += InstIdCodeField.BYTE_LENGTH;
        }
        if (known >= 9) {
            if (!side.parse(data, cursor)) {
                return false;
            }
            cursor += SideField.BYTE_LENGTH;
        }
        if (known >= 10) {
            if (!ordType.parse(data, cursor)) {
                return false;
            }
            cursor += OrdTypeField.BYTE_LENGTH;
        }
        if (known >= 11) {
            if (!tdMode.parse(data, cursor)) {
                return false;
            }
            cursor += TdModeField.BYTE_LENGTH;
        }
        if (known >= 12) {
            if (!szExponent.parse(data, cursor)) {
                return false;
            }
            cursor += SzExponentField.BYTE_LENGTH;
        }
        if (known >= 20) {
            if (!szMantissa.parse(data, cursor)) {
                return false;
            }
            cursor += SzMantissaField.BYTE_LENGTH;
        }
        if (known >= 21) {
            if (!pxExponent.parse(data, cursor)) {
                return false;
            }
            cursor += PxExponentField.BYTE_LENGTH;
        }
        if (known >= 29) {
            if (!pxMantissa.parse(data, cursor)) {
                return false;
            }
            cursor += PxMantissaField.BYTE_LENGTH;
        }
        if (known >= 37) {
            if (!clOrdId.parse(data, cursor)) {
                return false;
            }
            cursor += ClOrdIdField.BYTE_LENGTH;
        }
        if (known >= 45) {
            if (!tag.parse(data, cursor)) {
                return false;
            }
            cursor += TagField.BYTE_LENGTH;
        }
        if (known >= 46) {
            if (!rpiTakerAccess.parse(data, cursor)) {
                return false;
            }
            cursor += RpiTakerAccessField.BYTE_LENGTH;
        }
        if (wireBlock > known) {
            this.blockTrailer = Arrays.copyOfRange(data, offset + known, offset + wireBlock);
        }
        cursor = offset + wireBlock;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        int known = knownBytes();
        if (known >= 8) {
            cursor = instIdCode.encode(data, cursor);
        }
        if (known >= 9) {
            cursor = side.encode(data, cursor);
        }
        if (known >= 10) {
            cursor = ordType.encode(data, cursor);
        }
        if (known >= 11) {
            cursor = tdMode.encode(data, cursor);
        }
        if (known >= 12) {
            cursor = szExponent.encode(data, cursor);
        }
        if (known >= 20) {
            cursor = szMantissa.encode(data, cursor);
        }
        if (known >= 21) {
            cursor = pxExponent.encode(data, cursor);
        }
        if (known >= 29) {
            cursor = pxMantissa.encode(data, cursor);
        }
        if (known >= 37) {
            cursor = clOrdId.encode(data, cursor);
        }
        if (known >= 45) {
            cursor = tag.encode(data, cursor);
        }
        if (known >= 46) {
            cursor = rpiTakerAccess.encode(data, cursor);
        }
        int kept = Math.min(blockTrailer.length, wireBlock - known);
        System.arraycopy(blockTrailer, 0, data, offset + known, kept);
        Arrays.fill(data, offset + known + kept, offset + wireBlock, (byte) 0);
        cursor = offset + wireBlock;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.blockTrailer = new byte[0];
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if ((!decoded || field.hasValue()) && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if ((!decoded || field.hasValue()) && !field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "InstIdCode" -> Optional.of(instIdCode);
            case "Side" -> Optional.of(side);
            case "OrdType" -> Optional.of(ordType);
            case "TdMode" -> Optional.of(tdMode);
            case "SzExponent" -> Optional.of(szExponent);
            case "SzMantissa" -> Optional.of(szMantissa);
            case "PxExponent" -> Optional.of(pxExponent);
            case "PxMantissa" -> Optional.of(pxMantissa);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "Tag" -> Optional.of(tag);
            case "RpiTakerAccess" -> Optional.of(rpiTakerAccess);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof PlaceOrdersMessageOrdersGroupEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceOrdersMessageOrdersGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
