package omi.flyweights.databento.marketdata.normalized.dbn.v1.dispatch;

import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.BboMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.CbboMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.Cmbp1Msg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.ErrorMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.ImbalanceMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.InstrumentDefMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.MboMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.Mbp1Msg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.OhlcvMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.StatMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.StatusMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.SymbolMappingMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.SystemMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application.TradeMsg;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Message;
import org.agrona.DirectBuffer;

/**
 * Decodes the messages Record Body selects by Rtype, into the one flyweight it holds for each.
 *
 * <p>Decoding allocates nothing: the flyweight of the message's type is rewrapped and returned, so one returned is
 * valid until this decoder decodes the next message of its type. A decoder is not safe to share between threads.</p>
 */
public final class RecordRecordBodyDecoder {

    private final TradeMsg tradeMsg = new TradeMsg();

    private final Mbp1Msg mbp1Msg = new Mbp1Msg();

    private final OhlcvMsg ohlcvMsg = new OhlcvMsg();

    private final StatusMsg statusMsg = new StatusMsg();

    private final InstrumentDefMsg instrumentDefMsg = new InstrumentDefMsg();

    private final ImbalanceMsg imbalanceMsg = new ImbalanceMsg();

    private final ErrorMsg errorMsg = new ErrorMsg();

    private final SymbolMappingMsg symbolMappingMsg = new SymbolMappingMsg();

    private final SystemMsg systemMsg = new SystemMsg();

    private final StatMsg statMsg = new StatMsg();

    private final MboMsg mboMsg = new MboMsg();

    private final Cmbp1Msg cmbp1Msg = new Cmbp1Msg();

    private final CbboMsg cbboMsg = new CbboMsg();

    private final BboMsg bboMsg = new BboMsg();

    /**
     * Creates a decoder and the flyweights it rewraps.
     */
    public RecordRecordBodyDecoder() {
    }

    /**
     * Decodes one message.
     *
     * @param rtype the value selecting the message
     * @param buffer the bytes holding the message
     * @param offset where the message starts
     * @param end where the bytes the message may occupy end
     * @return the message's flyweight, wrapping it, or null when this library decodes no message of that type
     * @throws omi.flyweights.databento.marketdata.normalized.dbn.v1.types.DecodeException when the bytes are too few for the message selected
     */
    public Message decode(long rtype, DirectBuffer buffer, int offset, int end) {
        if (rtype == 0L) {
            tradeMsg.wrap(buffer, offset, end);
            return tradeMsg;
        }
        if (rtype == 1L) {
            mbp1Msg.wrap(buffer, offset, end);
            return mbp1Msg;
        }
        if (rtype == 17L) {
            ohlcvMsg.wrap(buffer, offset, end);
            return ohlcvMsg;
        }
        if (rtype == 18L) {
            statusMsg.wrap(buffer, offset, end);
            return statusMsg;
        }
        if (rtype == 19L) {
            instrumentDefMsg.wrap(buffer, offset, end);
            return instrumentDefMsg;
        }
        if (rtype == 20L) {
            imbalanceMsg.wrap(buffer, offset, end);
            return imbalanceMsg;
        }
        if (rtype == 21L) {
            errorMsg.wrap(buffer, offset, end);
            return errorMsg;
        }
        if (rtype == 22L) {
            symbolMappingMsg.wrap(buffer, offset, end);
            return symbolMappingMsg;
        }
        if (rtype == 23L) {
            systemMsg.wrap(buffer, offset, end);
            return systemMsg;
        }
        if (rtype == 24L) {
            statMsg.wrap(buffer, offset, end);
            return statMsg;
        }
        if (rtype == 32L) {
            ohlcvMsg.wrap(buffer, offset, end);
            return ohlcvMsg;
        }
        if (rtype == 33L) {
            ohlcvMsg.wrap(buffer, offset, end);
            return ohlcvMsg;
        }
        if (rtype == 34L) {
            ohlcvMsg.wrap(buffer, offset, end);
            return ohlcvMsg;
        }
        if (rtype == 35L) {
            ohlcvMsg.wrap(buffer, offset, end);
            return ohlcvMsg;
        }
        if (rtype == 36L) {
            ohlcvMsg.wrap(buffer, offset, end);
            return ohlcvMsg;
        }
        if (rtype == 160L) {
            mboMsg.wrap(buffer, offset, end);
            return mboMsg;
        }
        if (rtype == 177L) {
            cmbp1Msg.wrap(buffer, offset, end);
            return cmbp1Msg;
        }
        if (rtype == 192L) {
            cbboMsg.wrap(buffer, offset, end);
            return cbboMsg;
        }
        if (rtype == 193L) {
            cbboMsg.wrap(buffer, offset, end);
            return cbboMsg;
        }
        if (rtype == 194L) {
            cmbp1Msg.wrap(buffer, offset, end);
            return cmbp1Msg;
        }
        if (rtype == 195L) {
            bboMsg.wrap(buffer, offset, end);
            return bboMsg;
        }
        if (rtype == 196L) {
            bboMsg.wrap(buffer, offset, end);
            return bboMsg;
        }
        return null;
    }
}
