package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.BlockDetailsBlockType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Block Details Group.
 *
 * <p>
 * noBlockDetails
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BlockDetailsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #blockDetailsBlockType()} starts, from the entry's start.
     */
    public static final int BLOCK_DETAILS_BLOCK_TYPE_OFFSET = 0;

    /**
     * Where {@link #blockDetailsTradeType()} starts, from the entry's start.
     */
    public static final int BLOCK_DETAILS_TRADE_TYPE_OFFSET = 1;

    /**
     * Where {@link #blockDetailsMinQty()} starts, from the entry's start.
     */
    public static final int BLOCK_DETAILS_MIN_QTY_OFFSET = 4;

    /**
     * The decimal places of {@link #blockDetailsMinQty()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_DETAILS_MIN_QTY_DECIMALS = 9;

    private final TextView blockDetailsTradeTypeView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BlockDetailsGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * blockDetailsBlockType
     *
     * @return the value, or null when the protocol declares none for {@link #blockDetailsBlockTypeRaw()}
     */
    public BlockDetailsBlockType blockDetailsBlockType() {
        return BlockDetailsBlockType.get(blockDetailsBlockTypeRaw());
    }

    /**
     * blockDetailsBlockType
     *
     * @return the value as it was sent
     */
    public short blockDetailsBlockTypeRaw() {
        return (short) (buffer.getByte(offset + BLOCK_DETAILS_BLOCK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * blockDetailsTradeType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView blockDetailsTradeType() {
        return blockDetailsTradeTypeView.wrap(buffer, offset + BLOCK_DETAILS_TRADE_TYPE_OFFSET);
    }

    /**
     * blockDetailsTradeType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long blockDetailsTradeTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BLOCK_DETAILS_TRADE_TYPE_OFFSET);
    }

    /**
     * blockDetailsMinQty
     *
     * @return the raw integer, the value times ten to the power of BLOCK_DETAILS_MIN_QTY_DECIMALS
     */
    public long blockDetailsMinQty() {
        return Codec.getLongLE(buffer, offset + BLOCK_DETAILS_MIN_QTY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        BlockDetailsBlockType blockDetailsBlockType = blockDetailsBlockType();
        if (blockDetailsBlockType == null) {
            builder.append("blockDetailsBlockType=").append(blockDetailsBlockTypeRaw());
        }
        else {
            builder.append("blockDetailsBlockType=").append(blockDetailsBlockType.name());
        }
        builder.append(", blockDetailsTradeType=").append(blockDetailsTradeType());
        builder.append(", blockDetailsMinQty=").append(blockDetailsMinQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
